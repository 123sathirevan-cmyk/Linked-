package codex

import (
	"crypto/sha256"
	"encoding/base64"
	"encoding/hex"
	"encoding/json"
	"errors"
	"net/http"
	"os"
	"path/filepath"
	"strings"
)

const codexAccountBusy = "Codex is working. Wait for it to finish before switching accounts."

type savedAccount struct {
	ID    string `json:"id"`
	Email string `json:"email"`
}

func (m *Manager) turnsActive() bool {
	m.evMu.Lock()
	defer m.evMu.Unlock()
	return len(m.activeTurns) > 0 || len(m.pending) > 0 || m.loginPending
}

// Only sign-ins written by Codex's ChatGPT login are eligible. The ID distinguishes workspaces
// under the same email, without using any renewable token as the profile key.
func accountFromAuth(raw []byte) (savedAccount, bool) {
	var auth struct {
		Mode   string `json:"auth_mode"`
		Tokens struct {
			IDToken      string `json:"id_token"`
			AccountID    string `json:"account_id"`
			RefreshToken string `json:"refresh_token"`
		} `json:"tokens"`
	}
	if json.Unmarshal(raw, &auth) != nil || (auth.Mode != "" && auth.Mode != "chatgpt") || auth.Tokens.RefreshToken == "" {
		return savedAccount{}, false
	}
	parts := strings.Split(auth.Tokens.IDToken, ".")
	if len(parts) != 3 {
		return savedAccount{}, false
	}
	payload, err := base64.RawURLEncoding.DecodeString(parts[1])
	var identity struct {
		Subject string `json:"sub"`
		Email   string `json:"email"`
	}
	if err != nil || json.Unmarshal(payload, &identity) != nil || identity.Subject == "" || identity.Email == "" {
		return savedAccount{}, false
	}
	sum := sha256.Sum256([]byte(identity.Subject + "\x00" + auth.Tokens.AccountID))
	return savedAccount{ID: hex.EncodeToString(sum[:]), Email: identity.Email}, true
}

func writeAccountFile(path string, raw []byte) error {
	f, err := os.CreateTemp(filepath.Dir(path), ".account-*")
	if err != nil {
		return err
	}
	defer os.Remove(f.Name())
	_, writeErr := f.Write(raw)
	if err := f.Close(); err != nil {
		return err
	}
	if writeErr != nil {
		return writeErr
	}
	return os.Rename(f.Name(), path)
}

func (m *Manager) handleAccounts(w http.ResponseWriter, r *http.Request, path string) {
	if path == "/switch" && r.Method == http.MethodPost {
		if !m.accountMu.TryLock() {
			writeJSON(w, http.StatusOK, map[string]interface{}{"success": false, "error": codexAccountBusy})
			return
		}
		defer m.accountMu.Unlock()
	} else if r.Method == http.MethodGet {
		m.accountMu.RLock()
		defer m.accountMu.RUnlock()
	} else {
		m.accountMu.Lock()
		defer m.accountMu.Unlock()
	}
	authPath := filepath.Join(m.codexHome(), "auth.json")
	dir := filepath.Join(m.codexHome(), "antigem-accounts")
	raw, readErr := os.ReadFile(authPath)
	active, eligible := accountFromAuth(raw)
	fail := func(message string) {
		writeJSON(w, http.StatusOK, map[string]interface{}{"success": false, "error": message})
	}
	save := func() error {
		if !eligible {
			return errors.New("Sign in with ChatGPT using Codex file storage first.")
		}
		if err := os.MkdirAll(dir, 0700); err != nil {
			return err
		}
		return writeAccountFile(filepath.Join(dir, active.ID+".json"), raw)
	}

	switch {
	case path == "" && r.Method == http.MethodGet:
		profiles := []savedAccount{}
		entries, err := os.ReadDir(dir)
		if err != nil && !os.IsNotExist(err) {
			fail("Could not read saved Codex accounts.")
			return
		}
		for _, entry := range entries {
			if !entry.Type().IsRegular() || !strings.HasSuffix(entry.Name(), ".json") {
				continue
			}
			data, err := os.ReadFile(filepath.Join(dir, entry.Name()))
			if err != nil {
				continue
			}
			if account, ok := accountFromAuth(data); ok && entry.Name() == account.ID+".json" {
				profiles = append(profiles, account)
			}
		}
		writeJSON(w, http.StatusOK, map[string]interface{}{"success": true, "profiles": profiles, "activeId": active.ID, "canSave": eligible, "busy": m.turnsActive()})
		return
	case path == "/save" && r.Method == http.MethodPost:
		if !eligible {
			fail("No file-backed ChatGPT sign-in to save.")
			return
		}
		if err := save(); err != nil {
			fail("Could not save the current Codex account.")
			return
		}
	case path == "/switch" && r.Method == http.MethodPost:
		if m.turnsActive() {
			fail(codexAccountBusy)
			return
		}
		var body struct {
			ID string `json:"id"`
		}
		if json.NewDecoder(http.MaxBytesReader(w, r.Body, 4096)).Decode(&body) != nil || len(body.ID) != 64 {
			fail("Invalid Codex account.")
			return
		}
		if _, err := hex.DecodeString(body.ID); err != nil {
			fail("Invalid Codex account.")
			return
		}
		if body.ID == active.ID {
			writeJSON(w, http.StatusOK, map[string]interface{}{"success": true})
			return
		}
		saved, err := os.ReadFile(filepath.Join(dir, body.ID+".json"))
		selected, ok := accountFromAuth(saved)
		if err != nil || !ok || selected.ID != body.ID {
			fail("Saved Codex account is unavailable.")
			return
		}
		if !eligible && !os.IsNotExist(readErr) {
			fail("Sign out of the current Codex credential before switching.")
			return
		}
		// Stop only after the busy check. New RPCs cannot start while accountMu is held.
		m.Stop()
		if eligible {
			// Preserve the latest rotated tokens after the idle process has exited.
			raw, readErr = os.ReadFile(authPath)
			current, valid := accountFromAuth(raw)
			if readErr != nil || !valid || current.ID != active.ID || save() != nil {
				fail("Could not preserve the current Codex account.")
				return
			}
		}
		if err := writeAccountFile(authPath, saved); err != nil {
			fail("Could not switch Codex accounts.")
			return
		}
	default:
		http.NotFound(w, r)
		return
	}
	writeJSON(w, http.StatusOK, map[string]interface{}{"success": true})
}
