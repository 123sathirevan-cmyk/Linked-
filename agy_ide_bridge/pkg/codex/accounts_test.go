package codex

import (
	"encoding/base64"
	"encoding/json"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestAccountSwitchWaitsForActiveTurn(t *testing.T) {
	home := t.TempDir()
	t.Setenv("CODEX_HOME", home)
	m := NewManager(home, home, "")
	fixture := func(id string) []byte {
		claims, _ := json.Marshal(map[string]string{"sub": id, "email": id + "@example.invalid"})
		raw, _ := json.Marshal(map[string]interface{}{"auth_mode": "chatgpt", "tokens": map[string]string{
			"id_token": "header." + base64.RawURLEncoding.EncodeToString(claims) + ".signature", "refresh_token": "test-only",
		}})
		return raw
	}
	path := filepath.Join(home, "auth.json")
	call := func(method, route, body string) map[string]interface{} {
		t.Helper()
		response := httptest.NewRecorder()
		m.ServeHTTP(response, httptest.NewRequest(method, "/api/codex/accounts"+route, strings.NewReader(body)))
		var result map[string]interface{}
		if err := json.Unmarshal(response.Body.Bytes(), &result); err != nil {
			t.Fatal(err)
		}
		return result
	}
	saved, current := fixture("saved"), fixture("current")
	write := func(raw []byte) {
		t.Helper()
		if err := os.WriteFile(path, raw, 0600); err != nil {
			t.Fatal(err)
		}
	}
	write(saved)
	if result := call(http.MethodPost, "/save", "{}"); result["success"] != true {
		t.Fatal(result)
	}
	write(current)
	profile, _ := accountFromAuth(saved)
	body := `{"id":"` + profile.ID + `"}`
	m.activeTurns["test-thread"] = true
	if result := call(http.MethodPost, "/switch", body); result["error"] != codexAccountBusy {
		t.Fatal(result)
	}
	if got, _ := os.ReadFile(path); string(got) != string(current) {
		t.Fatal("busy switch changed active account")
	}
	delete(m.activeTurns, "test-thread")
	if result := call(http.MethodPost, "/switch", body); result["success"] != true {
		t.Fatal(result)
	}
	if got, _ := os.ReadFile(path); string(got) != string(saved) {
		t.Fatal("selected account did not become active")
	}
	previous, _ := accountFromAuth(current)
	if got, _ := os.ReadFile(filepath.Join(home, "antigem-accounts", previous.ID+".json")); string(got) != string(current) {
		t.Fatal("previous account was not preserved")
	}
	result := call(http.MethodGet, "", "")
	if result["success"] != true || strings.Contains(string(mustJSON(result)), "test-only") {
		t.Fatal("account listing exposed a credential")
	}
}
