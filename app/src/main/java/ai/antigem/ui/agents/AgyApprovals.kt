package ai.antigem.ui.agents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Terminal
import androidx.compose.material.icons.outlined.TravelExplore
import ai.antigem.data.remote.dto.PermissionScopes
import ai.antigem.domain.model.AgentKind
import ai.antigem.domain.model.ToolCall
import ai.antigem.domain.model.ToolType
import ai.antigem.ui.chat.PendingToolApproval
import ai.antigem.i18n.L

/**
 * Antigravity's pending tool approvals as approval-panel items: allow once, always allow (conversation /
 * workspace / everywhere), or deny with a reason.
 */
fun agyApprovalItems(
    pending: List<PendingToolApproval>,
    onApprove: (toolCall: ToolCall, messageId: String, scope: String) -> Unit,
    onReject: (toolCall: ToolCall, messageId: String, reason: String?) -> Unit
): List<ApprovalItem> = pending.map { approval ->
    val call = approval.toolCall
    val (icon, title) = when (call.toolType) {
        ToolType.BASH -> ai.antigem.ui.icons.LucideIcons.Terminal to L.common.runACommand
        ToolType.EDIT_FILE -> ai.antigem.ui.icons.LucideIcons.SquarePen to L.agents.agyApprovals.editAFile
        ToolType.VIEW_FILE, ToolType.LIST_DIR, ToolType.FIND, ToolType.GREP_SEARCH -> ai.antigem.ui.icons.LucideIcons.FolderOpen to L.agents.agyApprovals.readFiles
        ToolType.SEARCH_WEB -> ai.antigem.ui.icons.LucideIcons.Globe to L.common.searchTheWeb
        ToolType.READ_URL -> ai.antigem.ui.icons.LucideIcons.Globe to L.agents.agyApprovals.openAWebPage
        ToolType.GENERATE_IMAGE -> ai.antigem.ui.icons.LucideIcons.Image to L.agents.agyApprovals.generateAnImage
        ToolType.MCP -> ai.antigem.ui.icons.LucideIcons.Puzzle to L.agents.agyApprovals.useName(call.name.substringAfterLast("__"))
        else -> ai.antigem.ui.icons.LucideIcons.Shield to L.agents.agyApprovals.allowName(call.name)
    }
    val body = call.command.ifBlank { call.output }
    fun scope(label: String, description: String, value: String) =
        ApprovalChoice(label, description) { onApprove(call, approval.messageId, value) }
    ApprovalItem(
        key = call.id,
        agent = AgentKind.AGY,
        icon = icon,
        title = title,
        subtitle = call.name,
        preview = if (call.toolType == ToolType.BASH) "$ $body" else body,
        primary = ApprovalChoice(L.common.allow) { onApprove(call, approval.messageId, PermissionScopes.ONCE) },
        always = listOf(
            scope(L.agents.agyApprovals.forThisConversation, L.agents.agyApprovals.dontAskAgainInThisChat, PermissionScopes.CONVERSATION),
            scope(L.agents.agyApprovals.inThisWorkspace, L.agents.agyApprovals.dontAskAgainInThisProject, PermissionScopes.PROJECT),
            scope(L.agents.agyApprovals.everywhere, L.agents.agyApprovals.dontAskAgainAnywhere, PermissionScopes.GLOBAL)
        ),
        denyPlaceholder = L.agents.agyApprovals.tellAntigravityWhatToDoInstead,
        onDeny = { onReject(call, approval.messageId, it) }
    )
}
