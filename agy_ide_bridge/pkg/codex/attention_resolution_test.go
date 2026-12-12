package codex

import (
	"encoding/json"
	"os"
	"testing"

	"gemini-server/pkg/attention"
)

func TestAttentionApprovalPublishesResolution(t *testing.T) {
	m := NewManager(t.TempDir(), "", "")
	reader, writer, err := os.Pipe()
	if err != nil {
		t.Fatal(err)
	}
	defer reader.Close()
	defer writer.Close()
	m.proc = &process{gen: 1, stdin: writer, exited: make(chan struct{})}
	const key = "r1"
	m.pending[key] = &PendingRequest{
		Key: key, Method: "mcpServer/elicitation/request", ThreadID: "maya", rawID: json.RawMessage("7"), gen: 1,
	}
	m.pendingIDs["1:7"] = key

	if err := m.AnswerAttention(attention.Answer{ChatID: "maya", ItemID: key, Action: "approve"}); err != nil {
		t.Fatal(err)
	}
	if len(m.PendingRequests()) != 0 || len(m.events) != 1 {
		t.Fatal("expected the approval to clear and publish one resolution")
	}
	var frame struct {
		Key  string      `json:"key"`
		Data wireMessage `json:"data"`
	}
	if err := json.Unmarshal(m.events[0].frame, &frame); err != nil {
		t.Fatal(err)
	}
	if frame.Key != key || frame.Data.Method != "serverRequest/resolved" || threadIDOf(frame.Data.Params) != "maya" {
		t.Fatalf("unexpected resolution: %s", m.events[0].frame)
	}
}
