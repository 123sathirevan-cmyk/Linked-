package ai.antigem.ui.teams

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.scrollBy
import ai.antigem.ui.chat.ChatJumpButton
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.rememberCoroutineScope
import ai.antigem.data.files.AttachedFiles
import ai.antigem.data.files.FileExplorerApi
import kotlinx.coroutines.launch
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.runtime.key
import ai.antigem.ui.chat.ChatFeedCache
import ai.antigem.ui.chat.ChatFeedItem
import ai.antigem.ui.chat.StepGroups
import ai.antigem.ui.chat.StepGroupPill
import ai.antigem.ui.components.AgentWorkingSpinner
import ai.antigem.ui.components.MarkdownBlockView
import ai.antigem.ui.components.MessageBubble
import ai.antigem.ui.components.ThinkingAccordion
import ai.antigem.ui.components.isFeedText
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.layout.ContentScale
import ai.antigem.data.remote.PromptExpansion
import ai.antigem.ui.components.FullScreenImageDialog
import coil.compose.AsyncImage
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import ai.antigem.data.teams.ChatKind
import ai.antigem.data.teams.ChatLine
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import ai.antigem.data.teams.TeamCore
import ai.antigem.data.teams.chats.ChatEngine
import ai.antigem.data.teams.chats.ChatTurns
import ai.antigem.data.teams.safety.TeamNeeds
import ai.antigem.i18n.L
import ai.antigem.ui.components.mergedIntoRow
import ai.antigem.ui.components.toggleRowSemantics

/** A group, team chat or side chat on its own page (docs/teams/08-ui.md § Team chat screen). */
@Composable
fun TeamChatPage(chatId: String, isVisible: Boolean, onBack: () -> Unit) {
    val version by TeamCore.version.collectAsState()
    val chat = remember(chatId, version) { TeamCore.chat(chatId) }
    if (chat == null) {
        LaunchedEffect(Unit) { onBack() }
        return
    }
    var menu by remember { mutableStateOf(false) }
    var people by remember { mutableStateOf(false) }
    var confirmDelete by remember { mutableStateOf(false) }
    var groupName by remember(chatId) { mutableStateOf<String?>(null) }
    val widgetContext = LocalContext.current
    Column(Modifier.fillMaxSize().statusBarsPadding().imePadding()) {
        TeamsTopBar(title = chat.title, onBack = onBack) {
            Box {
                IconButton(onClick = { menu = true }) { Icon(Icons.Outlined.MoreVert, contentDescription = L.teams.teamChat.more) }
                DropdownMenu(expanded = menu, onDismissRequest = { menu = false }, shape = RoundedCornerShape(18.dp)) {
                    DropdownMenuItem(text = { Text(L.teams.teamChat.membersHere) }, onClick = { menu = false; people = true })
                    if (ai.antigem.ui.homescreen.GroupWidget.supports(chat) &&
                        ai.antigem.ui.homescreen.HomeWidgets.canPin(widgetContext)) {
                        DropdownMenuItem(text = { Text(widgetContext.getString(ai.antigem.R.string.widget_group_add)) },
                            onClick = {
                                menu = false
                                ai.antigem.ui.homescreen.GroupWidget.pin(widgetContext, chat.id)
                            })
                    }
                    if (chat.kind == ChatKind.GROUP) DropdownMenuItem(
                        text = { Text(L.teams.teamChat.renameGroup) },
                        onClick = { menu = false; groupName = chat.title }
                    )
                    val muted = chat.mutedUntil > System.currentTimeMillis()
                    if (muted) DropdownMenuItem(text = { Text(L.teams.teamChat.unmute) }, onClick = { menu = false; TeamCore.muteChat(chatId, 0) })
                    else {
                        DropdownMenuItem(text = { Text(L.teams.teamChat.muteFor1Hour) }, onClick = { menu = false; TeamCore.muteChat(chatId, System.currentTimeMillis() + 3_600_000) })
                        DropdownMenuItem(text = { Text(L.teams.teamChat.muteFor8Hours) }, onClick = { menu = false; TeamCore.muteChat(chatId, System.currentTimeMillis() + 8 * 3_600_000) })
                        DropdownMenuItem(text = { Text(L.teams.teamChat.muteUntilIUnmute) }, onClick = { menu = false; TeamCore.muteChat(chatId, Long.MAX_VALUE) })
                    }
                    if (chat.kind != ChatKind.TEAM) DropdownMenuItem(text = { Text(L.teams.teamChat.deleteChat) }, onClick = { menu = false; confirmDelete = true })
                }
            }
        }
        TeamChatContent(chatId = chatId, isVisible = isVisible, modifier = Modifier.weight(1f))
    }
    if (people) HoldsDialog(chatId) { people = false }
    groupName?.let { name ->
        AlertDialog(
            onDismissRequest = { groupName = null },
            title = { Text(L.teams.teamChat.renameGroup) },
            text = {
                OutlinedTextField(value = name, onValueChange = { groupName = it },
                    label = { Text(L.common.name) }, singleLine = true, modifier = Modifier.fillMaxWidth())
            },
            confirmButton = {
                TextButton(enabled = name.isNotBlank() && name.trim() != chat.title, onClick = {
                    ChatEngine.renameGroup(chatId, name)
                    groupName = null
                }) { Text(L.common.save) }
            },
            dismissButton = { TextButton(onClick = { groupName = null }) { Text(L.common.cancel) } }
        )
    }
    if (confirmDelete) AlertDialog(
        onDismissRequest = { confirmDelete = false },
        title = { Text(L.teams.teamChat.deleteThisChat) },
        text = { Text(L.teams.teamChat.itsLinesAreDeletedTheMembers) },
        confirmButton = { TextButton(onClick = { confirmDelete = false; TeamCore.deleteChat(chatId); onBack() }) { Text(L.teams.teamChat.delete) } },
        dismissButton = { TextButton(onClick = { confirmDelete = false }) { Text(L.teams.teamChat.cancel) } }
    )
}

/** Who is in the chat; switch one off to hold them here ("pause @Raj here"). */
@Composable
private fun HoldsDialog(chatId: String, onDismiss: () -> Unit) {
    val version by TeamCore.version.collectAsState()
    val chat = remember(chatId, version) { TeamCore.chat(chatId) } ?: return
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = { TextButton(onClick = onDismiss) { Text(L.teams.teamChat.done) } },
        title = { Text(L.teams.teamChat.membersHere) },
        text = {
            Column {
                Text(L.teams.teamChat.aMemberSwitchedOffIsOn, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                chat.memberIds.mapNotNull { TeamCore.member(it) }.forEach { m ->
                    Row(Modifier.fillMaxWidth().toggleRowSemantics(m.id !in chat.holds, { on -> ChatEngine.hold(chatId, m.id, !on) }).padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        MemberFace(m, 30.dp)
                        Spacer(Modifier.width(10.dp))
                        Text(if (m.id == chat.hostId) L.teams.teamChat.nameHost(m.name) else m.name, modifier = Modifier.weight(1f))
                        Switch(checked = m.id !in chat.holds, onCheckedChange = { on -> ChatEngine.hold(chatId, m.id, !on) }, modifier = Modifier.mergedIntoRow())
                    }
                }
            }
        }
    )
}

/** The lines, the working row, the queue strip and the composer (embedded in the team page too). */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TeamChatContent(
    chatId: String,
    isVisible: Boolean,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val version by TeamCore.version.collectAsState()
    val speakingMap by ChatEngine.speaking.collectAsState()
    val queuedMap by ChatEngine.queued.collectAsState()
    val progressMap by ChatTurns.progress.collectAsState()
    val chat = remember(chatId, version) { TeamCore.chat(chatId) } ?: return
    val lines = remember(chatId, version) { TeamCore.lines(chatId) }
    val roundSpeaker = speakingMap[chatId]
    val speaking = (roundSpeaker ?: progressMap.keys.firstOrNull { it.first == chatId }?.second)?.let { TeamCore.member(it) }
    val progress = speaking?.let { progressMap[chatId to it.id] }
    val liveReplies = progress?.replies.orEmpty()
    val latestLine = lines.lastOrNull()
    val liveTextFetched = remember(liveReplies) {
        ai.antigem.data.teams.run.FinalText.of(liveReplies).text.isNotBlank()
    }
    val preview = remember(chatId) { TeamReplyPreview(latestLine?.seq) }
    val fallbackSeq = remember(preview, latestLine?.seq) {
        latestLine?.takeIf {
            isVisible && it.seq != preview.lastLineSeq && it.speaker == preview.memberId &&
                !preview.hadLiveText && !(speaking?.id == it.speaker && liveTextFetched)
        }?.seq
    }
    SideEffect {
        if (!isVisible || (latestLine?.seq != preview.lastLineSeq && latestLine?.speaker == preview.memberId)) {
            preview.memberId = null
            preview.hadLiveText = false
        }
        preview.lastLineSeq = latestLine?.seq
        if (isVisible && speaking != null) {
            if (preview.memberId != speaking.id) preview.hadLiveText = false
            preview.memberId = speaking.id
            preview.hadLiveText = preview.hadLiveText || liveTextFetched
        }
    }
    val fallbackText = latestLine?.takeIf { it.seq == fallbackSeq }?.let { line ->
        key(line.seq) {
            revealTeamReply(line.text, isVisible && (speaking == null || speaking.id == line.speaker) && !liveTextFetched)
        }
    }
    val hasDraft = speaking != null
    var needsOpen by remember(chatId) { mutableStateOf(false) }
    var commandOpen by remember(chatId) { mutableStateOf(false) }
    val matchesNeed: (TeamNeeds.Item) -> Boolean = { item ->
        val nativeId = item.chatId
        val taskId = item.taskId
        (item.kind == "approval" || item.kind == "question") &&
            ((nativeId != null && TeamCore.db.sessionByNative(nativeId)?.chatId == chatId) ||
                (taskId != null && TeamCore.db.task(taskId)?.let { ai.antigem.data.teams.tasks.TaskEngine.chatFor(it) } == chatId))
    }
    val needs by TeamNeeds.items.collectAsState()
    val speakingNeedsInput = speaking?.let { member ->
        needs.any { it.memberId == member.id && matchesNeed(it) }
    } == true
    val queued = queuedMap[chatId].orEmpty()
    val listState = rememberLazyListState()
    var followLatest by remember(chatId) { mutableStateOf(true) }
    val readOlderMessages = remember(chatId, listState) {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (source == NestedScrollSource.UserInput && available.y > 0 && listState.canScrollBackward) {
                    followLatest = false
                }
                return Offset.Zero
            }

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                if (consumed.y < 0 && !listState.canScrollForward) followLatest = true
                return Offset.Zero
            }
        }
    }
    var composer by androidx.compose.runtime.saveable.rememberSaveable(chatId, stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue())
    }
    val text = composer.text
    val cursor = composer.selection.end
    val word = text.take(cursor).takeLastWhile { !it.isWhitespace() }
    fun insertToken(token: String) {
        val start = cursor - word.length
        val end = cursor + text.drop(cursor).takeWhile {
            it.isLetterOrDigit() || it in "_-" || (!word.startsWith('@') && it in ".:/")
        }.length
        val insert = token + if (token.endsWith(':') || text.getOrNull(end)?.isWhitespace() == true) "" else " "
        val caret = start + insert.length + if (insert == token && !token.endsWith(':') && end < text.length) 1 else 0
        composer = TextFieldValue(text.replaceRange(start, end, insert), TextRange(caret))
    }
    var previewFile by remember(chatId) { mutableStateOf<TeamAttachmentPreview?>(null) }
    var replyTo by remember(chatId) { mutableStateOf<ChatLine?>(null) }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var files by remember(chatId) { mutableStateOf<List<android.net.Uri>>(emptyList()) }
    var uploading by remember(chatId) { mutableStateOf(false) }
    var uploadFailed by remember(chatId) { mutableStateOf(false) }
    var attachmentMenu by remember(chatId) { mutableStateOf(false) }
    var forwardSeq by remember(chatId) { mutableStateOf<Long?>(null) }
    var cameraUri by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf<android.net.Uri?>(null) }
    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { saved ->
        if (saved) cameraUri?.let { files = (files + it).distinct() }
        cameraUri = null
    }
    val openCamera = {
        runCatching {
            val photo = java.io.File.createTempFile("teams_camera_", ".jpg", context.cacheDir)
            val uri = androidx.core.content.FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", photo)
            cameraUri = uri
            camera.launch(uri)
        }.onFailure { uploadFailed = true }
        Unit
    }
    val cameraPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) openCamera()
    }
    val photos = rememberLauncherForActivityResult(ActivityResultContracts.PickMultipleVisualMedia()) { picked ->
        files = (files + picked).distinct()
        uploadFailed = false
    }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { picked ->
        files = (files + picked).distinct()
        uploadFailed = false
    }
    val recipients = if (files.isEmpty()) emptyList() else ChatEngine.attachmentRecipients(chat, text)
    // seen while on screen: no unread dot, no notification for this chat
    DisposableEffect(chatId, isVisible) {
        if (isVisible) {
            TeamsNav.viewing(chatId)
            context.getSharedPreferences("last_open_chat", android.content.Context.MODE_PRIVATE).edit()
                .putString("id", chatId).putString("kind", "team").apply()
        }
        onDispose { TeamsNav.notViewing(chatId) }
    }
    LaunchedEffect(listState, isVisible) {
        if (!isVisible) return@LaunchedEffect
        snapshotFlow {
            val layout = listState.layoutInfo
            val index = layout.totalItemsCount - 1
            val last = layout.visibleItemsInfo.lastOrNull { it.index == index }
            if (followLatest && index >= 0) {
                index to last?.let { it.offset + it.size + layout.afterContentPadding - layout.viewportEndOffset }
            } else null
        }.collectLatest { target ->
            if (target != null) {
                val (index, remaining) = target
                if (remaining == null) listState.scrollToItem(index)
                else if (remaining > 0) listState.scrollBy(remaining.toFloat())
            }
        }
    }
    LaunchedEffect(lines.size, hasDraft, isVisible) {
        if (isVisible) {
            TeamCore.markRead(chatId)
            ai.antigem.data.teams.attention.TeamNotifier.clear(chatId)
        }
    }
    Column(modifier.fillMaxWidth()) {
        if (chat.kind == ChatKind.SIDE) {
            Surface(color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth()) {
                Text(L.teams.teamChat.aSideChatBetweenColleaguesYou,
                    style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            }
        }
        Box(Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(Modifier.fillMaxSize().nestedScroll(readOlderMessages), state = listState,
                contentPadding = PaddingValues(12.dp, 8.dp, 12.dp, 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (lines.isEmpty()) item {
                    Text(
                        if (chat.kind == ChatKind.TEAM) L.teams.teamChat.theTeamChatWriteToThe
                        else L.teams.teamChat.writeToStartNameAsksOne,
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth().padding(24.dp)
                    )
                }
                items(lines, key = { it.seq }) { l ->
                    val displayText = if (l.seq == fallbackSeq) fallbackText ?: l.text else l.text
                    LineRow(l, lines, displayText) { replyTo = l }
                    if (l.speaker == "user") {
                        val attachments = remember(chat, l.seq) { ChatEngine.attachments(chat, l.seq) }
                        if (attachments.isNotEmpty()) LazyRow(
                            Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
                        ) {
                            items(attachments) { file ->
                                val preview = TeamAttachmentPreview(
                                    file.path.substringAfterLast('/'), FileExplorerApi.rawUrl(file.path),
                                    file.mimeType, file.path
                                )
                                TeamAttachmentTile(preview, onOpen = { previewFile = preview })
                            }
                        }
                    }
                    if (l.speaker == "user" && ChatEngine.canForward(chat, l.seq)) {
                        TextButton(onClick = { forwardSeq = l.seq }) { Text(L.teams.teamChat.forwardAttachment) }
                    }
                }
                if (speaking != null) item(key = "live-reply-${speaking.id}") {
                    Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), verticalAlignment = Alignment.Top) {
                        MemberFace(speaking, 30.dp, FaceState.WORKING)
                        Spacer(Modifier.width(8.dp))
                        Column(Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(speaking.name, style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
                                if (roundSpeaker != null) {
                                    TextButton(onClick = { ChatEngine.stop(chatId) }) { Text(L.teams.teamChat.stop) }
                                }
                            }
                            TeamLiveReply(liveReplies)
                            val attention = when {
                                speakingNeedsInput -> L.teams.teamChat.nameWaitingForYou(speaking.name)
                                progress?.error != null -> L.teams.teamChat.nameReportedError(speaking.name, progress.error)
                                progress?.stalled == true && progress.tool != null -> L.teams.teamChat.nameWaitingOnTool(
                                    speaking.name, L.teams.teamChat.toolElapsed(progress.tool, progress.toolSeconds))
                                progress?.stalled == true -> L.teams.teamChat.nameNoRecentProgress(speaking.name)
                                else -> null
                            }
                            if (attention != null) {
                                Text(attention, style = MaterialTheme.typography.bodySmall,
                                    modifier = if (progress?.tool != null) Modifier.clickable { commandOpen = true } else Modifier)
                            } else {
                                AgentWorkingSpinner(
                                    color = when (speaking.agentKind) {
                                        ai.antigem.domain.model.AgentKind.CLAUDE -> ai.antigem.ui.components.ClaudeAccent
                                        ai.antigem.domain.model.AgentKind.CODEX -> ai.antigem.ui.components.CodexAccent
                                        ai.antigem.domain.model.AgentKind.OPENCODE -> ai.antigem.ui.components.OpenCodeAccent
                                        ai.antigem.domain.model.AgentKind.DSH -> ai.antigem.ui.components.DshAccent
                                        ai.antigem.domain.model.AgentKind.LOCAL -> ai.antigem.ui.components.LocalAccent
                                        else -> ai.antigem.ui.components.AgyAccent
                                    },
                                    claude = speaking.agentKind == ai.antigem.domain.model.AgentKind.CLAUDE
                                )
                            }
                        }
                    }
                }
            }
            ChatJumpButton(listState, isAtBottom = { !listState.canScrollForward },
                rowCount = listState.layoutInfo.totalItemsCount, minimumRows = 1, onJump = {
                    followLatest = true
                })
        }
        forwardSeq?.let { seq ->
            AlertDialog(
                onDismissRequest = { forwardSeq = null },
                title = { Text(L.teams.teamChat.forwardAttachment) },
                text = {
                    Column(Modifier.verticalScroll(rememberScrollState())) {
                        chat.memberIds.filter { it != chat.hostId }.mapNotNull { TeamCore.member(it) }.forEach { member ->
                            TextButton(onClick = {
                                ChatEngine.forwardAttachment(chatId, seq, member.id)
                                forwardSeq = null
                            }) { Text(member.name) }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = { forwardSeq = null }) { Text(L.common.cancel) } }
            )
        }
        if (!compact) NeedsStrip(matchesNeed) { needsOpen = true }
        if (needsOpen) NeedsDialog(matchesNeed) { needsOpen = false }
        val command = progress?.tool
        if (commandOpen && command != null) {
            AlertDialog(
                onDismissRequest = { commandOpen = false },
                title = { Text(L.teams.teamChat.commandDetails) },
                text = {
                    Column(Modifier.verticalScroll(rememberScrollState())) {
                        Text(command, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)
                        progress.toolOutput?.let { Text(it, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace) }
                    }
                },
                confirmButton = { TextButton(onClick = { commandOpen = false }) { Text(L.common.close) } }
            )
        }
        if (queued.isNotEmpty()) {
            Text(L.teams.teamChat.queuedMessages, modifier = Modifier.padding(horizontal = 12.dp),
                style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            LazyRow(Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(queued.size) { i ->
                    AssistChip(onClick = { ChatEngine.dropQueued(chatId, i) }, label = {
                        Text(queued[i].text.take(40).ifBlank { L.common.files }, maxLines = 1)
                    },
                        trailingIcon = { Icon(Icons.Outlined.Close, contentDescription = L.teams.teamChat.removeFromTheQueue, modifier = Modifier.size(16.dp)) })
                }
            }
        }
        if (word.startsWith("@")) {
            val names = chat.memberIds.mapNotNull { TeamCore.member(it)?.name } + "all"
            LazyRow(Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(names.filter { it.startsWith(word.drop(1), true) }) { n ->
                    AssistChip(onClick = { insertToken("@$n") }, label = { Text("@$n") })
                }
            }
        }
        if (word.startsWith("/plu:")) {
            val suggestions = PromptExpansion.pluginSuggestions(word.removePrefix("/plu:"))
            if (suggestions.isNotEmpty()) LazyRow(
                Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(suggestions) { suggestion ->
                    AssistChip(onClick = { insertToken(suggestion.command) }, label = { Text(suggestion.name) })
                }
            }
        }
        replyTo?.let { r ->
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(L.teams.teamChat.replyingToSpeakernameValue(speakerName(r), r.text.take(50)), style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f),
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                IconButton(onClick = { replyTo = null }) { Icon(Icons.Outlined.Close, contentDescription = L.teams.teamChat.cancelReply) }
            }
        }
        if (files.isNotEmpty()) {
            val names = recipients.joinToString(", ") { TeamCore.member(it)?.name.orEmpty() }
            Text(
                when {
                    uploading -> L.teams.teamChat.uploadingFiles
                    uploadFailed -> L.teams.teamChat.uploadFailed
                    names.isBlank() -> L.teams.teamChat.chooseRecipients
                    else -> L.teams.teamChat.filesToMembers(files.size, names)
                },
                modifier = Modifier.padding(horizontal = 12.dp),
                style = MaterialTheme.typography.bodySmall
            )
        }
        Surface(
            modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(8.dp),
            shape = RoundedCornerShape(24.dp),
            color = ai.antigem.theme.AppColors.card,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f))
        ) {
            Column(Modifier.padding(8.dp)) {
                if (files.isNotEmpty()) LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(files, key = { it.toString() }) { uri ->
                        val preview by produceState(
                            TeamAttachmentPreview(uri.lastPathSegment.orEmpty(), uri.toString(), ""), uri
                        ) {
                            value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                                val resolver = context.contentResolver
                                val name = runCatching {
                                    resolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)
                                        ?.use { if (it.moveToFirst()) it.getString(0) else null }
                                }.getOrNull()
                                val fileName = name ?: uri.lastPathSegment.orEmpty()
                                val mime = runCatching { resolver.getType(uri) }.getOrNull()
                                TeamAttachmentPreview(fileName, uri.toString(), mime ?: AttachedFiles.mimeOf(fileName))
                            }
                        }
                        TeamAttachmentTile(preview, onOpen = { previewFile = preview }, onRemove = if (uploading) null else {{
                            files = files - uri
                            uploadFailed = false
                        }})
                    }
                }
                val inputColor = MaterialTheme.colorScheme.onSurface
                BasicTextField(
                    value = composer, onValueChange = { composer = it }, enabled = !uploading,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
                    maxLines = if (compact) 3 else 6, textStyle = MaterialTheme.typography.bodyLarge.copy(color = inputColor),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    decorationBox = { field ->
                        Box {
                            if (text.isEmpty()) Text(
                                if (chat.kind == ChatKind.TEAM) L.teams.teamChat.writeToTheTeam else L.teams.teamChat.writeToTheGroup,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            field()
                        }
                    }
                )
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Box {
                        IconButton(enabled = !uploading, onClick = { attachmentMenu = true },
                            modifier = Modifier.size(40.dp).background(inputColor.copy(alpha = 0.08f), CircleShape)) {
                            Icon(Icons.Outlined.Add, contentDescription = L.teams.teamChat.attachFiles)
                        }
                        DropdownMenu(expanded = attachmentMenu, onDismissRequest = { attachmentMenu = false }, shape = RoundedCornerShape(18.dp)) {
                            DropdownMenuItem(text = { Text(L.teams.teamChat.camera) }, onClick = {
                                attachmentMenu = false
                                val permission = android.Manifest.permission.CAMERA
                                if (androidx.core.content.ContextCompat.checkSelfPermission(context, permission) ==
                                    android.content.pm.PackageManager.PERMISSION_GRANTED) openCamera()
                                else cameraPermission.launch(permission)
                            })
                            DropdownMenuItem(text = { Text(L.teams.teamChat.photos) }, onClick = {
                                attachmentMenu = false
                                photos.launch(androidx.activity.result.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            })
                            DropdownMenuItem(text = { Text(L.common.files) }, onClick = {
                                attachmentMenu = false
                                picker.launch(arrayOf("*/*"))
                            })
                            DropdownMenuItem(text = { Text(L.common.plugins) }, onClick = {
                                attachmentMenu = false
                                val before = text.take(cursor)
                                val prefix = if (before.lastOrNull()?.isWhitespace() != false) "/plu:" else " /plu:"
                                val gap = if (text.getOrNull(cursor)?.isWhitespace() == false) " " else ""
                                composer = TextFieldValue(text.replaceRange(cursor, cursor, prefix + gap), TextRange(cursor + prefix.length))
                            })
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    val canSend = !uploading && if (files.isEmpty()) text.isNotBlank() else recipients.isNotEmpty()
                    Surface(enabled = canSend, onClick = {
                        followLatest = true
                        if (files.isEmpty()) {
                            ChatEngine.postUser(chatId, text.trim(), replyTo?.seq)
                            composer = TextFieldValue()
                            replyTo = null
                        } else {
                            uploading = true
                            uploadFailed = false
                            val message = text.trim()
                            val picked = files
                            scope.launch {
                                val folder = "${AttachedFiles.UPLOADS_DIR}/${java.util.UUID.randomUUID()}"
                                var sent = false
                                try {
                                    val refs = picked.map { uri -> uploadTeamFile(context, uri, folder) }
                                    ChatEngine.postUser(chatId, message, replyTo?.seq, refs)
                                    sent = true
                                    files = emptyList()
                                    composer = TextFieldValue()
                                    replyTo = null
                                } catch (cancel: kotlinx.coroutines.CancellationException) {
                                    throw cancel
                                } catch (_: Exception) {
                                    uploadFailed = true
                                } finally {
                                    uploading = false
                                    if (!sent) kotlinx.coroutines.withContext(kotlinx.coroutines.NonCancellable) {
                                        runCatching { FileExplorerApi.delete(listOf(folder)) }
                                    }
                                }
                            }
                        }
                    }, shape = CircleShape, modifier = Modifier.size(40.dp),
                        color = if (canSend) MaterialTheme.colorScheme.primary else inputColor.copy(alpha = 0.08f)) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.ArrowUpward, contentDescription = L.teams.teamChat.send,
                                tint = if (canSend) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(19.dp))
                        }
                    }
                }
            }
        }
    }
    previewFile?.let { file ->
        if (file.image) FullScreenImageDialog(file.url, file.name) { previewFile = null }
        else Dialog(onDismissRequest = { previewFile = null }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
            Surface(Modifier.fillMaxSize()) {
                Column(Modifier.statusBarsPadding().navigationBarsPadding().padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(file.name, modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                        IconButton(onClick = { previewFile = null }) {
                            Icon(Icons.Outlined.Close, contentDescription = L.common.close)
                        }
                    }
                    val content by produceState<String?>(null, file) {
                        if (file.mime.startsWith("text/") || file.mime == "application/json") {
                            value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                                runCatching {
                                    fun read(stream: java.io.InputStream): String = stream.bufferedReader().use { reader ->
                                        val buffer = CharArray(64 * 1024)
                                        val count = reader.read(buffer).coerceAtLeast(0)
                                        String(buffer, 0, count)
                                    }
                                    if (file.path == null) {
                                        context.contentResolver.openInputStream(android.net.Uri.parse(file.url))?.use(::read)
                                    } else {
                                        val request = okhttp3.Request.Builder().url(file.url).build()
                                        FileExplorerApi.transferClient.newCall(request).execute().use { response ->
                                            response.body?.takeIf { response.isSuccessful }?.byteStream()?.use(::read)
                                        }
                                    }
                                }.getOrNull()
                            }
                        }
                    }
                    content?.let { body ->
                        SelectionContainer(Modifier.weight(1f).verticalScroll(rememberScrollState())) { Text(body) }
                    }
                    var opening by remember(file) { mutableStateOf(false) }
                    val previewScope = rememberCoroutineScope()
                    TextButton(enabled = !opening, onClick = {
                        opening = true
                        previewScope.launch {
                            try {
                                val uri = if (file.path == null) Result.success(android.net.Uri.parse(file.url))
                                else ai.antigem.data.files.FileOpener.uriFor(context, file.path)
                                val error = uri.fold(onSuccess = {
                                    ai.antigem.data.files.FileOpener.view(context, it, file.name, contentMime = file.mime)
                                }, onFailure = { L.files.fileOpener.couldNotOpenName(file.name) })
                                if (error == null) previewFile = null
                                else ai.antigem.ui.components.AppToastHelper.showToast(error, ai.antigem.ui.components.ChatToastType.ERROR)
                            } finally {
                                opening = false
                            }
                        }
                    }) { Text(L.common.open) }
                }
            }
        }
    }
}

private data class TeamAttachmentPreview(val name: String, val url: String, val mime: String, val path: String? = null) {
    val image get() = mime.startsWith("image/")
}

@Composable
private fun TeamAttachmentTile(file: TeamAttachmentPreview, onOpen: () -> Unit, onRemove: (() -> Unit)? = null) {
    Box {
        Surface(onClick = onOpen, shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
            if (file.image) {
                AsyncImage(file.url, contentDescription = file.name, modifier = Modifier.size(100.dp), contentScale = ContentScale.Crop)
            } else Text(file.name, maxLines = 2, overflow = TextOverflow.Ellipsis,
                modifier = Modifier.widthIn(max = 180.dp).padding(start = 12.dp, end = if (onRemove == null) 12.dp else 44.dp, top = 12.dp, bottom = 12.dp))
        }
        if (onRemove != null) IconButton(onClick = onRemove, modifier = Modifier.align(Alignment.TopEnd)
            .size(36.dp).background(MaterialTheme.colorScheme.surface, CircleShape)) {
            Icon(Icons.Outlined.Close, contentDescription = L.common.remove)
        }
    }
}

@Composable
private fun TeamLiveReply(messages: List<ai.antigem.domain.model.ChatMessage>) {
    if (messages.isEmpty()) return
    val context = LocalContext.current
    val preferences = remember(context) { ai.antigem.data.preferences.AuthPreferences(context.applicationContext) }
    val grouping by preferences.groupAgentSteps.collectAsState(initial = true)
    val minimum by preferences.groupStepsMin.collectAsState(initial = 2)
    var expanded by remember(messages.first().id) { mutableStateOf(emptySet<String>()) }
    val model = messages.last().modelId.orEmpty()
    val blocks = remember(messages, model) { ChatFeedCache.buildFeedItems(messages, model) }
    val feed = remember(blocks, grouping, minimum, expanded, messages) {
        StepGroups.apply(blocks, grouping, minimum, expanded, messages)
    }
    feed.forEach { row ->
        key(row.key) {
            when (row) {
                is ChatFeedItem.AssistantThinking -> ThinkingAccordion(row.thoughtText, row.durationMs, row.isStreaming)
                is ChatFeedItem.AssistantBlock -> {
                    if (row.block.isFeedText) {
                        SelectionContainer { MarkdownBlockView(row.block, Modifier.padding(vertical = 2.dp)) }
                    } else {
                        MarkdownBlockView(row.block, Modifier.padding(vertical = 2.dp))
                    }
                }
                is ChatFeedItem.StepGroup -> StepGroupPill(row, onToggle = {
                    expanded = if (row.key in expanded) expanded - row.key else expanded + row.key
                })
                is ChatFeedItem.StreamingMessage -> SelectionContainer {
                    MessageBubble(row.message, modelId = model, showStats = false)
                }
                else -> Unit
            }
        }
    }
}

private class TeamReplyPreview(var lastLineSeq: Long?) {
    var memberId: String? = null
    var hadLiveText = false
}

@Composable
private fun revealTeamReply(target: String, animate: Boolean): String {
    var shown by remember { mutableStateOf("") }
    LaunchedEffect(target, animate) {
        if (!animate) {
            shown = target
            return@LaunchedEffect
        }
        shown = target.commonPrefixWith(shown)
        while (shown.length < target.length) {
            val remaining = target.codePointCount(shown.length, target.length)
            val step = ((remaining + 59) / 60).coerceAtLeast(2).coerceAtMost(remaining)
            shown = target.substring(0, target.offsetByCodePoints(shown.length, step))
            delay(24)
        }
    }
    return if (animate) target.commonPrefixWith(shown) else target
}

private suspend fun uploadTeamFile(context: android.content.Context, uri: android.net.Uri, folder: String): AttachedFiles.Ref {
    val resolver = context.contentResolver
    val name = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
        resolver.query(uri, arrayOf(android.provider.OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
            if (it.moveToFirst()) it.getString(0) else null
        }
    }.orEmpty().replace(Regex("[^\\p{L}\\p{N} ._-]"), "_").take(150).trim().takeUnless { it in setOf("", ".", "..") }
        ?: "attachment"
    var size = 0L
    val result = FileExplorerApi.upload(
        input = { resolver.openInputStream(uri) ?: throw java.io.IOException("Cannot open attachment") },
        length = -1,
        targetPath = "$folder/${java.util.UUID.randomUUID()}/$name"
    ) { size = it }
    val path = result.path?.takeIf { result.ok } ?: throw java.io.IOException("Attachment upload failed")
    return AttachedFiles.Ref(path, resolver.getType(uri) ?: AttachedFiles.mimeOf(name), size)
}

private fun speakerName(l: ChatLine) = when (l.speaker) {
    "user" -> "you"
    "core" -> "AntiGem"
    else -> TeamCore.member(l.speaker)?.name ?: L.teams.teamChat.aFormerMember
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun LineRow(l: ChatLine, all: List<ChatLine>, displayText: String, onReply: () -> Unit) {
    var menu by remember { mutableStateOf(false) }
    var tellWrong by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val replied = l.replyTo?.let { r -> all.firstOrNull { it.seq == r } }
    when (l.speaker) {
        "core" -> if (l.taskRef != null) {
            // a task card: one line that updates in place; tap → the task
            Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth().clickable { TeamsNav.openTask(l.taskRef) }) {
                Text(l.text, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp))
            }
        } else Text(l.text, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        "user" -> Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
            Column(
                Modifier.widthIn(max = 320.dp).background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(14.dp))
                    .combinedClickable(onClick = {}, onLongClick = { menu = true }).padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                replied?.let { Text("↪ ${speakerName(it)}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer) }
                Text(l.text, color = MaterialTheme.colorScheme.onPrimaryContainer, style = MaterialTheme.typography.bodyMedium)
            }
            LineMenu(menu, l, onDismiss = { menu = false }, onReply = onReply, onTellWrong = {}, context = context)
        }
        else -> {
            val m = TeamCore.member(l.speaker)
            Row(Modifier.fillMaxWidth()) {
                if (m != null) MemberFace(m, 30.dp) else Spacer(Modifier.size(30.dp))
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text(m?.name ?: L.teams.teamChat.aFormerMember, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.clickable(onClickLabel = L.teams.teamChat.more) { menu = true })
                    SelectionContainer {
                        ai.antigem.ui.components.MarkdownContent(content = displayText)
                    }
                    l.digest?.let { Text(it, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    // the user's reaction (quiet feedback for the member's next turn, docs/teams/05-growth.md)
                    l.reactions?.let { r -> Text(if (r == "up") L.teams.teamChat.good else L.teams.teamChat.notGood, style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
                LineMenu(menu, l, onDismiss = { menu = false }, onReply = onReply, onTellWrong = { tellWrong = true }, context = context)
            }
            if (tellWrong && m != null) TellWrongDialog(m.name, onDismiss = { tellWrong = false }) { text ->
                tellWrong = false
                ai.antigem.data.teams.growth.Growth.tellWrong(l.seq, text)
                ai.antigem.ui.components.AppToastHelper.showToast(L.teams.teamChat.nameGetsThisInTheNext(m.name), ai.antigem.ui.components.ChatToastType.INFO)
            }
        }
    }
}

/** Long-press → "Tell Raj what was wrong": a short correction kept for the member's next turn (nothing runs now). */
@Composable
private fun TellWrongDialog(name: String, onDismiss: () -> Unit, onSend: (String) -> Unit) {
    var text by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(L.teams.teamChat.tellNameWhatWasWrong(name)) },
        text = {
            Column {
                Text(L.teams.teamChat.nameGetsThisInTheNext(name), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                OutlinedTextField(value = text, onValueChange = { text = it }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp), maxLines = 5,
                    placeholder = { Text(L.teams.teamChat.whatWasWrongInALine) })
            }
        },
        confirmButton = { TextButton(enabled = text.isNotBlank(), onClick = { onSend(text.trim()) }) { Text(L.teams.teamChat.send) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(L.teams.teamChat.cancel) } }
    )
}

@Composable
private fun LineMenu(open: Boolean, l: ChatLine, onDismiss: () -> Unit, onReply: () -> Unit, onTellWrong: () -> Unit, context: android.content.Context) {
    DropdownMenu(expanded = open, onDismissRequest = onDismiss, shape = RoundedCornerShape(18.dp)) {
        TeamCore.member(l.speaker)?.let { m ->
            val g = ai.antigem.data.teams.growth.Growth
            if (l.reactions != "up") DropdownMenuItem(text = { Text(L.teams.teamChat.good) }, onClick = { onDismiss(); g.react(l.seq, "up") })
            if (l.reactions != "down") DropdownMenuItem(text = { Text(L.teams.teamChat.notGood) }, onClick = { onDismiss(); g.react(l.seq, "down") })
            if (l.reactions != null) DropdownMenuItem(text = { Text(L.teams.teamChat.removeReaction) }, onClick = { onDismiss(); g.react(l.seq, null) })
            DropdownMenuItem(text = { Text(L.teams.teamChat.tellNameWhatWasWrong(m.name)) }, onClick = { onDismiss(); onTellWrong() })
        }
        if (l.speaker != "user") DropdownMenuItem(text = { Text(L.teams.teamChat.reply) }, onClick = { onDismiss(); onReply() })
        DropdownMenuItem(text = { Text(L.teams.teamChat.copy) }, onClick = { onDismiss(); ai.antigem.data.clipboard.SafeClipboard.copy(context, L.teams.teamChat.teamChat, l.text) })
    }
}
