# Harness Plus — alpha development

Base: AndroidHarness commit 2fa9aa7f876a581df579b766f745e834241c54e9, MIT. AntiGem is a feature reference only; no GPL source copied.

First increment: the local interactive terminal menu offers Shell, Codex, Claude Code, OpenCode and Antigravity. Each selection has a workspace-specific PTY, reusing the original terminal, Linux environment and keepalive. Existing SSH command mode is unchanged.

External CLIs must already be installed and compatible with Android. This is not native chat integration. External tools run as the app UID, outside Harness's native agent approval policy; test only in disposable workspaces. No automatic installation, credentials, root access or changed application ID is introduced.

Next: verified runtime installation, Codex app-server adapter, Claude streaming JSON adapter, OpenCode server adapter, Antigravity bridge, native session/approval handling, remote development, checkpoints, X11 and authorized REA integration. Preserve the original Compose design and workflows.

Build: `./gradlew :app:testDebugUnitTest :app:assembleDebug`. Debug signing is not stable across runners. Full device testing is required.
