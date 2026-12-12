package ai.antigem.ui.homescreen

import android.app.KeyguardManager
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalContext
import androidx.glance.LocalState
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.lazy.LazyColumn
import androidx.glance.appwidget.lazy.items
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.state.PreferencesGlanceStateDefinition
import androidx.glance.unit.ColorProvider
import ai.antigem.R
import ai.antigem.data.homescreen.HomeLinks
import ai.antigem.data.homescreen.HomePrefs
import ai.antigem.data.local.LocalEnvironmentManager
import ai.antigem.data.teams.ChatKind
import ai.antigem.data.teams.TeamChat
import ai.antigem.data.teams.TeamCore
import ai.antigem.data.teams.safety.TeamNeeds
import ai.antigem.data.teams.store.TeamFiles
import ai.antigem.data.teams.store.TeamsDb
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GroupWidget : GlanceAppWidget() {
    override val sizeMode = SizeMode.Exact

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        HomePrefs.init(context)
        provideContent {
            HomeWidgetTheme {
                val state = LocalState.current as? Preferences
                val chatId = state?.get(CHAT_ID)
                val showMessages = state?.get(SHOW_MESSAGES) != "0"
                val current by produceState<GroupSnapshot?>(null, chatId, showMessages) {
                    value = null
                    if (chatId != null) {
                        combine(TeamCore.version, TeamNeeds.items, HomePrefs.hideTitles) { _, _, hidden -> hidden }
                            .conflate().collect { hidden ->
                                value = withContext(Dispatchers.IO) {
                                    runCatching { snapshot(context, chatId, showMessages && !hidden) }.getOrNull()
                                }
                            }
                    }
                }
                GroupContent(chatId, current, state?.get(REVIEW_ID))
            }
        }
    }

    companion object {
        internal val CHAT_ID = stringPreferencesKey("group_chat_id")
        internal val SHOW_MESSAGES = stringPreferencesKey("group_show_messages")
        internal val REVIEW_ID = stringPreferencesKey("group_review_id")

        fun supports(chat: TeamChat): Boolean = chat.kind == ChatKind.GROUP || chat.kind == ChatKind.TEAM

        suspend fun groups(context: Context): List<TeamChat> = withContext(Dispatchers.IO) {
            if (TeamCore.attached) return@withContext TeamCore.chats().filter(::supports)
            val file = TeamFiles.under(LocalEnvironmentManager.getHomeDir(context)).dbFile
            if (!file.isFile) return@withContext emptyList()
            runCatching {
                TeamsDb(context.applicationContext, file).use { it.chats().filter(::supports) }
            }.getOrDefault(emptyList())
        }

        internal fun observe(context: Context, scope: CoroutineScope) {
            scope.launch {
                combine(TeamCore.version, TeamNeeds.items) { _, _ -> Unit }.conflate().collect {
                    HomeWidgets.update(context, WidgetKind.GROUP)
                }
            }
        }

        fun pin(context: Context, chatId: String) {
            if (Build.VERSION.SDK_INT < 26 || !HomeWidgets.canPin(context)) return
            val callback = Intent(context, GroupWidgetPinnedReceiver::class.java)
                .setData(Uri.Builder().scheme("antigem").authority("pin-group").appendPath(chatId).build())
            val result = PendingIntent.getBroadcast(
                context, 0, callback, PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_MUTABLE
            )
            AppWidgetManager.getInstance(context)
                .requestPinAppWidget(ComponentName(context, GroupWidgetReceiver::class.java), null, result)
        }
    }
}

class GroupWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = GroupWidget()
}

class GroupWidgetPinnedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID)
        val provider = AppWidgetManager.getInstance(context).getAppWidgetInfo(id)?.provider
        if (provider != ComponentName(context, GroupWidgetReceiver::class.java)) return
        val chatId = intent.data?.pathSegments?.singleOrNull() ?: return
        val pending = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                if (GroupWidget.groups(context).none { it.id == chatId }) return@launch
                val glanceId = GlanceAppWidgetManager(context).getGlanceIdBy(id)
                updateAppWidgetState(context, glanceId) { it[GroupWidget.CHAT_ID] = chatId }
                GroupWidget().update(context, glanceId)
            } finally {
                pending.finish()
            }
        }
    }
}

private data class GroupSnapshot(
    val workingCount: Int,
    val messages: List<ai.antigem.data.teams.ChatLine>,
    val request: TeamNeeds.Item?,
    val messagesVisible: Boolean
)

private fun snapshot(context: Context, chatId: String, showMessages: Boolean): GroupSnapshot? {
    fun read(db: TeamsDb, chat: TeamChat, active: Boolean): GroupSnapshot {
        val needs = if (active) groupApprovals(chat.id, TeamNeeds.items.value) else emptyList()
        val messages = if (showMessages) db.lines(chat.id, limit = 40).asReversed()
            .filter { it.speaker != "core" && it.text.isNotBlank() } else emptyList()
        return GroupSnapshot(
            if (active) workingInGroup(chat, needs).size else 0,
            messages,
            needs.minByOrNull { it.createdAt },
            showMessages
        )
    }
    if (TeamCore.attached) {
        val chat = TeamCore.chat(chatId)?.takeIf { GroupWidget.supports(it) } ?: return null
        return read(TeamCore.db, chat, active = true)
    }
    val file = TeamFiles.under(LocalEnvironmentManager.getHomeDir(context)).dbFile
    if (!file.isFile) return null
    return TeamsDb(context.applicationContext, file).use { db ->
        db.chat(chatId)?.takeIf { GroupWidget.supports(it) }?.let { read(db, it, active = false) }
    }
}

@Composable
private fun GroupContent(chatId: String?, snapshot: GroupSnapshot?, reviewId: String?) {
    val context = LocalContext.current
    val colors = GlanceTheme.colors
    val request = snapshot?.request
    val attention = request != null
    val reviewing = request != null && request.id == reviewId && snapshot?.messagesVisible == true
    val panel = if (attention) GlanceModifier.cornerRadius(20.dp).background(fixed(0xFF431812)) else GlanceModifier
    val text = if (attention) fixed(0xFFFFF0EA) else colors.onSurface
    val secondary = if (attention) fixed(0xFFFFC8B6) else colors.onSurfaceVariant
    Column(widgetRoot(GlanceModifier.fillMaxSize()).padding(3.dp)) {
        Column(panel.fillMaxSize().padding(8.dp)) {
            if (snapshot == null) {
                Label(context.getString(if (chatId == null) R.string.widget_group_choose else R.string.widget_group_missing),
                    12.sp, secondary, maxLines = 2)
                return@Column
            }
            Row(GlanceModifier.fillMaxWidth().padding(bottom = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                val status = if (snapshot.workingCount == 0) context.getString(R.string.widget_group_idle)
                    else context.getString(R.string.widget_group_working, snapshot.workingCount)
                Label(status, 11.sp, secondary, modifier = GlanceModifier.defaultWeight())
                if (request != null) {
                    val action = if (snapshot.messagesVisible) {
                        actionRunCallback<GroupReviewAction>(actionParametersOf(
                            GroupReviewAction.requestId to request.id,
                            GroupReviewAction.verb to if (reviewing) "close" else "open"
                        ))
                    } else open(context, HomeLinks.Target.TeamNeed(request.id))
                    val description = when {
                        reviewing -> R.string.widget_group_close_review
                        request.isMcpPermission -> R.string.widget_group_permission
                        else -> R.string.widget_group_waiting
                    }
                    Box(GlanceModifier.cornerRadius(20.dp).background(fixed(0xFFAB3022)).clickable(action).padding(7.dp)) {
                        Image(ImageProvider(R.drawable.ic_widget_group_fire), context.getString(description),
                            modifier = GlanceModifier.size(16.dp))
                    }
                }
            }
            val thread = GlanceModifier.fillMaxWidth().defaultWeight()
            when {
                reviewing && request != null -> LazyColumn(thread) {
                    item {
                        Column(GlanceModifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            if (request.why.isNotBlank()) Label(request.why, 11.sp, secondary, maxLines = 6)
                            Label(request.text, 14.sp, text, maxLines = 120)
                        }
                    }
                    item {
                        Row(GlanceModifier.fillMaxWidth().padding(top = 5.dp)) {
                            GroupReviewButton(request.id, "deny", context.getString(R.string.widget_group_deny), text)
                            Spacer(GlanceModifier.width(8.dp))
                            GroupReviewButton(request.id, "approve", context.getString(R.string.widget_group_approve), text)
                        }
                    }
                }
                snapshot.messages.isEmpty() -> Label(
                    context.getString(if (snapshot.messagesVisible) R.string.widget_group_no_messages else R.string.widget_group_messages_hidden),
                    12.sp, secondary, maxLines = 2)
                else -> LazyColumn(thread) {
                    items(snapshot.messages, itemId = { it.seq }) { line ->
                        val text = if (line.text.length <= 2500) line.text else line.text.take(2500) + "…"
                        GroupMessage(text, line.speaker == "user", attention)
                    }
                }
            }
        }
    }
}

@Composable
private fun GroupReviewButton(requestId: String, verb: String, label: String, color: ColorProvider) {
    Label(label, 12.sp, color, bold = true, modifier = GlanceModifier.cornerRadius(16.dp)
        .background(fixed(0xFFAB3022)).clickable(actionRunCallback<GroupReviewAction>(actionParametersOf(
            GroupReviewAction.requestId to requestId, GroupReviewAction.verb to verb
        ))).padding(horizontal = 10.dp, vertical = 8.dp))
}

@Composable
private fun GroupMessage(text: String, sent: Boolean, attention: Boolean) {
    val colors = GlanceTheme.colors
    val bubble = when {
        attention -> fixed(if (sent) 0xFF803529 else 0xFF592018)
        sent -> colors.primaryContainer
        else -> cardColor()
    }
    val ink = when {
        attention -> fixed(0xFFFFF0EA)
        sent -> colors.onPrimaryContainer
        else -> colors.onSurface
    }
    Row(GlanceModifier.fillMaxWidth().padding(bottom = 5.dp)) {
        if (sent) Spacer(GlanceModifier.width(18.dp))
        Label(text, 14.sp, ink, maxLines = 120, modifier = GlanceModifier.defaultWeight().cornerRadius(16.dp)
            .background(bubble).padding(horizontal = 9.dp, vertical = 7.dp))
        if (!sent) Spacer(GlanceModifier.width(18.dp))
    }
}

class GroupReviewAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val id = parameters[requestId] ?: return
        val action = parameters[verb] ?: return
        val keyguard = context.getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager
        if (keyguard.isKeyguardLocked || !TeamCore.attached || HomePrefs.hideTitles.value) return
        if (action !in setOf("open", "close", "approve", "deny")) return
        val state = getAppWidgetState(context, PreferencesGlanceStateDefinition, glanceId)
        val chatId = state[GroupWidget.CHAT_ID] ?: return
        if (state[GroupWidget.SHOW_MESSAGES] == "0") return
        val item = groupApprovals(chatId, TeamNeeds.items.value).firstOrNull { it.id == id } ?: return
        var submit = false
        updateAppWidgetState(context, glanceId) { prefs ->
            if (prefs[GroupWidget.CHAT_ID] != chatId || prefs[GroupWidget.SHOW_MESSAGES] == "0") return@updateAppWidgetState
            if (action == "open") prefs[GroupWidget.REVIEW_ID] = id
            else if (prefs[GroupWidget.REVIEW_ID] == id) {
                prefs.remove(GroupWidget.REVIEW_ID)
                submit = action == "approve" || action == "deny"
            }
        }
        if (submit && TeamNeeds.items.value.any { it == item }) TeamNeeds.answer(item, action)
        GroupWidget().update(context, glanceId)
    }

    companion object {
        val requestId = ActionParameters.Key<String>("group_request_id")
        val verb = ActionParameters.Key<String>("group_request_verb")
    }
}
