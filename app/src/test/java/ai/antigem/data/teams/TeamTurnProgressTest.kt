package ai.antigem.data.teams

import ai.antigem.data.teams.engine.EngineSession
import ai.antigem.data.teams.run.TurnRunner
import ai.antigem.domain.model.AgentKind
import ai.antigem.domain.model.ChatMessage
import ai.antigem.domain.model.MessageRole
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.delay
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TeamTurnProgressTest {
    @Test
    fun publishesCurrentReplyAndApprovalBeforeTheTurnSettles() = runTest {
        val old = reply("Previous answer")
        val draft = reply("Checking the browser")
        val final = reply("Checked")
        val snapshots = listOf(
            EngineSession.Snapshot(true, false, null, "old", 1, old),
            EngineSession.Snapshot(true, true, null, "draft", 3, draft),
            EngineSession.Snapshot(false, false, null, "final", 3, final)
        ).iterator()
        val session = object : EngineSession(AgentKind.CODEX, "native") {
            private var sent = false
            override fun snapshot() = snapshots.next()
            override suspend fun messages() = if (sent) {
                listOf(old, ChatMessage(conversationId = nativeId, role = MessageRole.USER, content = "Check"), final)
            } else listOf(old)
            override suspend fun send(text: String) { sent = true }
            override suspend fun stop() = Unit
            override fun release() = Unit
        }
        val progress = mutableListOf<EngineSession.Snapshot>()

        val outcome = TurnRunner.run(session, "Check", TurnRunner.Timing(pollMs = 1, settleMs = 0),
            onProgress = { snapshot, _ -> progress.add(snapshot) })

        assertEquals(3, progress.size)
        assertNull(progress[0].reply)
        assertEquals(draft, progress[1].reply)
        assertTrue(progress[1].needsApproval)
        assertFalse(progress[2].needsApproval)
        assertEquals("done", outcome.status)
        assertEquals("Checked", outcome.text)
    }

    @Test
    fun slowAntigravityPreviewArrivesBeforeFinalRead() = runTest {
        val answer = reply("Live text and tools")
        var sent = false
        var previewSeen = false
        var polls = 0
        val session = object : EngineSession(AgentKind.AGY, "native") {
            override fun snapshot(): Snapshot {
                polls++
                check(polls < 40) { "Live preview never arrived" }
                return Snapshot(!previewSeen, false, null, "running", 0)
            }
            override suspend fun messages(): List<ChatMessage> {
                if (!sent) return emptyList()
                delay(1_000)
                return listOf(answer)
            }
            override suspend fun send(text: String) { sent = true }
            override suspend fun stop() = Unit
            override fun release() = Unit
        }
        val outcome = TurnRunner.run(session, "Check", TurnRunner.Timing(pollMs = 200, settleMs = 0),
            onProgress = { snapshot, _ ->
                if (snapshot.running && snapshot.reply == answer) previewSeen = true
            })
        assertTrue(previewSeen)
        assertEquals("done", outcome.status)
    }

    private fun reply(text: String) =
        ChatMessage(conversationId = "native", role = MessageRole.ASSISTANT, content = text)
}
