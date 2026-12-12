package ai.antigem.data.teams.run

import ai.antigem.data.teams.engine.EngineSession
import ai.antigem.domain.model.AgentKind
import ai.antigem.domain.model.ChatMessage
import ai.antigem.domain.model.MessageRole
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Runs one turn on a member session and waits for it to settle (docs/teams/02-runtime.md § Ends of a turn): sent →
 * seen working → idle for a moment, or never started within the grace time, or no progress for too long.
 */
object TurnRunner {

    data class Outcome(
        /** done | failed | timeout | stopped */
        val status: String,
        val text: String,
        val error: String?,
        val needsApproval: Boolean,
        val startedAt: Long,
        val endedAt: Long
    )

    data class Timing(
        val pollMs: Long = 200,
        /** A turn that never shows as running within this time is taken as finished (or failed when nothing came). */
        val startGraceMs: Long = 25_000,
        /** Idle this long after running = settled. */
        val settleMs: Long = 1_500,
        /** No visible progress for this long = stopped as timed out. */
        val noProgressMs: Long = 20 * 60_000L,
        /** Hard cap for one turn. */
        val maxMs: Long = 60 * 60_000L
    )

    suspend fun run(
        s: EngineSession, text: String, timing: Timing = Timing(),
        onSent: () -> Unit = {}, onProgress: ((EngineSession.Snapshot, Long) -> Unit)? = null
    ): Outcome = coroutineScope {
        val startedAt = System.currentTimeMillis()
        val before = runCatching { s.messages().size }.getOrElse { s.snapshot().messageCount }
        s.send(text)
        onSent()
        var seenRunning = false
        var lastSig = ""
        var progressAt = startedAt
        var idleSince = 0L
        var needsApproval = false
        var lastPreviewAt = 0L
        var previewReply: ChatMessage? = null
        var previewFetch: Deferred<ChatMessage?>? = null
        while (true) {
            delay(timing.pollMs)
            val now = System.currentTimeMillis()
            val snap = s.snapshot()
            if (snap.sig != lastSig) { lastSig = snap.sig; progressAt = now }
            needsApproval = snap.needsApproval
            // the member's own team tools never wait for the user
            if (snap.needsApproval && s.approveTeamTools()) continue
            if (snap.needsApproval) progressAt = now
            if (onProgress != null) {
                // Antigravity's headless sessions keep their trajectory in the hub.
                if (previewFetch?.isCompleted == true) {
                    val updated = previewFetch?.await()
                    previewFetch = null
                    if (updated != null && (updated.content != previewReply?.content ||
                            updated.toolCalls != previewReply?.toolCalls || updated.thoughtText != previewReply?.thoughtText)) {
                        previewReply = updated
                        progressAt = now
                    }
                }
                if (s.agent == AgentKind.AGY && previewFetch == null && now - lastPreviewAt >= 850) {
                    lastPreviewAt = now
                    previewFetch = async {
                        withTimeoutOrNull(8_000) {
                            try {
                                s.messages().drop(before).lastOrNull { it.role == MessageRole.ASSISTANT }
                            } catch (ex: CancellationException) {
                                throw ex
                            } catch (_: Exception) {
                                null
                            }
                        }
                    }
                }
                val reply = if (s.agent == AgentKind.AGY) previewReply else snap.reply?.takeIf { snap.messageCount > before }
                onProgress(snap.copy(reply = reply), now - progressAt)
            }
            if (snap.running || snap.needsApproval) {
                seenRunning = true
                idleSince = 0L
                if (now - progressAt > timing.noProgressMs || now - startedAt > timing.maxMs) {
                    runCatching { s.stop() }
                    previewFetch?.cancel()
                    return@coroutineScope finish(s, before, "timeout", startedAt, needsApproval, "No progress for ${(now - progressAt) / 60_000} min")
                }
                continue
            }
            if (seenRunning) {
                if (idleSince == 0L) idleSince = now
                if (now - idleSince >= timing.settleMs) {
                    previewFetch?.cancel()
                    return@coroutineScope finish(s, before, "done", startedAt, false, snap.error)
                }
            } else if (now - startedAt > timing.startGraceMs) {
                // some agents finish before the watcher ever sees them running: a reply after the message counts
                previewFetch?.cancel()
                val r = finish(s, before, "done", startedAt, false, snap.error)
                return@coroutineScope if (r.text.isBlank() && r.error == null) r.copy(status = "failed", error = "The agent never started the turn") else r
            }
        }
        @Suppress("UNREACHABLE_CODE")
        error("Turn polling ended unexpectedly")
    }

    private suspend fun finish(s: EngineSession, before: Int, status: String, startedAt: Long, needsApproval: Boolean, error: String?): Outcome {
        val msgs = runCatching { s.messages() }.getOrDefault(emptyList())
        val ft = FinalText.of(msgs, before)
        val err = error ?: ft.error
        val st = if (status == "done" && err != null && ft.text.isBlank()) "failed" else status
        return Outcome(st, ft.text, err, needsApproval, startedAt, System.currentTimeMillis())
    }
}
