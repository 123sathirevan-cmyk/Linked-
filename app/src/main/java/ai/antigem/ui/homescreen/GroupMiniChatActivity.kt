package ai.antigem.ui.homescreen

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import ai.antigem.R
import ai.antigem.SafeComponentActivity
import ai.antigem.data.homescreen.HomeLinks
import ai.antigem.data.local.LocalServerManager
import ai.antigem.data.service.AntiGemService
import ai.antigem.data.teams.TeamChat
import ai.antigem.data.teams.TeamCore
import ai.antigem.data.teams.safety.TeamNeeds
import ai.antigem.data.teams.tasks.TaskEngine
import ai.antigem.i18n.L
import ai.antigem.theme.AppFontScale
import ai.antigem.theme.GeminiTheme
import ai.antigem.theme.LocalAppFontScale
import ai.antigem.theme.isSystemInDarkThemeRobust
import ai.antigem.ui.chat.ChatViewModelHolder
import ai.antigem.ui.components.LocalTalkBackOn
import ai.antigem.ui.components.PermissionUtils
import ai.antigem.ui.components.SafeActionModeLayout
import ai.antigem.ui.components.rememberTalkBackOn
import ai.antigem.ui.teams.NeedRow
import ai.antigem.ui.teams.TeamChatContent

/** Only the launcher's signed group widget can open this translucent activity. */
class GroupMiniChatActivity : SafeComponentActivity() {
    private var target by mutableStateOf<HomeLinks.Target.GroupMiniChat?>(null)
    private var fontScale = 1f
    private var chatWindowResumed by mutableStateOf(false)

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(newBase)
        fontScale = AppFontScale.applyTo(this, newBase)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        target = HomeLinks.parse(intent.data) as? HomeLinks.Target.GroupMiniChat
        if (target == null) {
            finish()
            return
        }
        enableEdgeToEdge()
        window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND)
        window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT))
        val viewModel = ChatViewModelHolder.get(application)
        if (!TeamCore.attached && PermissionUtils.hasNotificationPermission(this)) {
            AntiGemService.start(this, fromForeground = true)
            LocalServerManager.autoStartOnAppLaunch(this)
        }
        TeamCore.attach(application, viewModel)
        setContent {
            val link = target ?: return@setContent
            val initialMode = remember { viewModel.authPreferences.getThemeModeSync() }
            val mode by viewModel.themeMode.collectAsState(initialMode)
            val dark = when (mode) {
                "DARK" -> true
                "LIGHT" -> false
                else -> isSystemInDarkThemeRobust()
            }
            val talkBack = rememberTalkBackOn()
            CompositionLocalProvider(LocalAppFontScale provides fontScale, LocalTalkBackOn provides talkBack) {
                GeminiTheme(darkTheme = dark) {
                    key(link) { GroupMiniChat(link, chatWindowResumed, onClose = ::finish) }
                }
            }
        }
        SafeActionModeLayout.wrapContent(this)
    }

    override fun onResume() {
        super.onResume()
        chatWindowResumed = true
    }

    override fun onPause() {
        chatWindowResumed = false
        super.onPause()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        target = HomeLinks.parse(intent.data) as? HomeLinks.Target.GroupMiniChat
        if (target == null) finish()
    }
}

private fun taskChat(taskId: String?): String? =
    taskId?.let(TeamCore.db::task)?.let(TaskEngine::chatFor)

internal fun groupApprovals(chatId: String, items: List<TeamNeeds.Item>): List<TeamNeeds.Item> =
    items.filter { item ->
        item.responseKind == "approval" &&
            (item.chatId == chatId ||
                item.chatId?.let(TeamCore.db::sessionByNative)?.chatId == chatId ||
                taskChat(item.taskId) == chatId)
    }

internal fun workingInGroup(chat: TeamChat, needs: List<TeamNeeds.Item>): List<String> =
    chat.memberIds.mapNotNull { id ->
        val member = TeamCore.member(id) ?: return@mapNotNull null
        if (!TeamCore.isWorking(id) || needs.any { it.memberId == id }) return@mapNotNull null
        val workingHere = TeamCore.sessionsOf(id).any { session ->
            TeamCore.turnState[session.id] == 0L &&
                (session.chatId == chat.id || taskChat(session.taskId) == chat.id)
        }
        member.name.takeIf { workingHere }
    }

@Composable
private fun GroupMiniChat(link: HomeLinks.Target.GroupMiniChat, visible: Boolean, onClose: () -> Unit) {
    val chatId = link.chatId
    val version by TeamCore.version.collectAsState()
    val needs by TeamNeeds.items.collectAsState()
    val chat = remember(chatId, version) { TeamCore.chat(chatId)?.takeIf { GroupWidget.supports(it) } }
    val requests = remember(chatId, needs, version) { groupApprovals(chatId, needs) }
    val working = remember(chat, version, requests) { chat?.let { workingInGroup(it, requests) }.orEmpty() }
    var selectedRequest by rememberSaveable { mutableStateOf(link.requestId) }
    val request = requests.firstOrNull { it.id == selectedRequest }
    val showReview = request != null
    val attention = requests.isNotEmpty()
    val state = rememberSaveableStateHolder()
    val focus = LocalFocusManager.current
    BackHandler {
        if (showReview) selectedRequest = null else onClose()
    }

    BoxWithConstraints(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().imePadding()) {
        val minWidth = minOf(240.dp, maxWidth).value
        val minHeight = minOf(220.dp, maxHeight).value
        val availableWidth = maxWidth.value
        val availableHeight = maxHeight.value
        var preferredWidth by rememberSaveable { mutableFloatStateOf(minOf(335f, availableWidth * 0.88f)) }
        var preferredHeight by rememberSaveable { mutableFloatStateOf(minOf(460f, availableHeight * 0.72f)) }
        val width = preferredWidth.coerceIn(minWidth, availableWidth)
        val height = preferredHeight.coerceIn(minHeight, availableHeight)
        var left by rememberSaveable { mutableFloatStateOf((availableWidth - width) / 2f) }
        var top by rememberSaveable { mutableFloatStateOf((availableHeight - height) / 3f) }
        val x = left.coerceIn(0f, availableWidth - width)
        val y = top.coerceIn(0f, availableHeight - height)
        val density = LocalDensity.current.density
        val move = rememberUpdatedState<(Float, Float) -> Unit> { dx, dy ->
            val rightLimit = availableWidth - preferredWidth.coerceIn(minWidth, availableWidth)
            val bottomLimit = availableHeight - preferredHeight.coerceIn(minHeight, availableHeight)
            left = (left.coerceIn(0f, rightLimit) + dx / density).coerceIn(0f, rightLimit)
            top = (top.coerceIn(0f, bottomLimit) + dy / density).coerceIn(0f, bottomLimit)
        }
        val resize = rememberUpdatedState<(Float, Float) -> Unit> { dx, dy ->
            left = x
            top = y
            val rightLimit = (availableWidth - x).coerceAtLeast(minWidth)
            val bottomLimit = (availableHeight - y).coerceAtLeast(minHeight)
            preferredWidth = (preferredWidth.coerceIn(minWidth, rightLimit) + dx / density).coerceIn(minWidth, rightLimit)
            preferredHeight = (preferredHeight.coerceIn(minHeight, bottomLimit) + dy / density).coerceIn(minHeight, bottomLimit)
        }
        Box(Modifier.fillMaxSize().clickable(
            indication = null,
            interactionSource = null,
            onClick = onClose
        ))
        val shape = RoundedCornerShape(22.dp)
        Surface(
            modifier = Modifier.absoluteOffset(x.dp, y.dp).size(width.dp, height.dp),
            shape = shape,
            color = MaterialTheme.colorScheme.background,
            border = BorderStroke(1.dp, if (attention) Color(0xFFFF664D) else MaterialTheme.colorScheme.outlineVariant),
            shadowElevation = 16.dp
        ) {
            Column {
                val headerText = if (attention) Color(0xFFFFF0EA) else MaterialTheme.colorScheme.onSurface
                Row(
                    Modifier.fillMaxWidth()
                        .background(if (attention) Color(0xFF8C291F) else MaterialTheme.colorScheme.surfaceContainer)
                        .pointerInput(Unit) {
                            detectDragGestures { change, delta -> change.consume(); move.value(delta.x, delta.y) }
                        }
                        .padding(start = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f).padding(vertical = 8.dp)) {
                        Box(Modifier.align(Alignment.CenterHorizontally).size(30.dp, 3.dp)
                            .clip(RoundedCornerShape(50)).background(headerText.copy(alpha = 0.45f)))
                        Spacer(Modifier.height(5.dp))
                        Text(chat?.title ?: stringResource(R.string.widget_group_title), color = headerText,
                            style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(
                            if (working.isEmpty()) stringResource(R.string.widget_group_idle)
                            else working.joinToString(", "),
                            color = headerText.copy(alpha = 0.82f), style = MaterialTheme.typography.labelSmall,
                            maxLines = 1, overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (attention) IconButton(onClick = {
                        focus.clearFocus()
                        selectedRequest = if (showReview) null else requests.minByOrNull { it.createdAt }?.id
                    }) {
                        Icon(painterResource(R.drawable.ic_widget_group_fire),
                            contentDescription = stringResource(R.string.group_mini_review), tint = headerText,
                            modifier = Modifier.size(22.dp))
                    }
                    IconButton(onClick = onClose) {
                        Icon(Icons.Outlined.Close, contentDescription = L.common.close, tint = headerText)
                    }
                }
                when {
                    chat == null -> Text(stringResource(R.string.widget_group_missing), Modifier.weight(1f).padding(12.dp))
                    request != null -> LazyColumn(Modifier.fillMaxWidth().weight(1f), contentPadding = PaddingValues(12.dp)) {
                        item(key = request.id) { NeedRow(request) }
                        items(requests.filter { it.id != request.id }, key = { it.id }) { pending ->
                            HorizontalDivider()
                            NeedRow(pending)
                        }
                        item { TextButton(onClick = { selectedRequest = null }) { Text(L.common.close) } }
                    }
                    else -> Box(Modifier.weight(1f)) {
                        state.SaveableStateProvider(chatId) {
                            TeamChatContent(chatId, isVisible = visible, modifier = Modifier.fillMaxSize(), compact = true)
                        }
                    }
                }
                val resizeLabel = stringResource(R.string.group_mini_resize)
                Box(
                    Modifier.align(Alignment.End).size(40.dp, 20.dp)
                        .semantics { contentDescription = resizeLabel }
                        .pointerInput(Unit) {
                            detectDragGestures { change, delta -> change.consume(); resize.value(delta.x, delta.y) }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text("◢", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}
