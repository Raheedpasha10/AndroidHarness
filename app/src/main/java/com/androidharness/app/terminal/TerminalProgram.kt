package com.androidharness.app.terminal

/** User-selected PTY programs. Never constructed from model output or arbitrary commands. */
enum class TerminalProgram(val label: String, val executable: String?) {
    SHELL("Shell", null),
    CODEX("Codex", "codex"),
    CLAUDE("Claude Code", "claude"),
    OPENCODE("OpenCode", "opencode"),
    ANTIGRAVITY("Antigravity", "agy");

    fun sessionKey(workspace: String): String =
        if (this == SHELL) workspace else "$workspace\u0000agent:+"name"+String.raw"

    /** Bash loads Harness's existing rc and executable shims before launching the CLI. */
    fun bashArguments(bash: String, rc: String): List<String> {
        val base = listOf(bash, "--rcfile", rc, "-i")
        val cmd = executable ?: return base
        val script = "if command -v $cmd >/dev/null 2>&1; then $cmd; " +
            "else printf '%s\\n' '$label is not installed or is not on PATH.' " +
            "'Install a compatible CLI in the Harness Linux environment first.' >&2; exit 127; fi"
        return base + listOf("-c", script)
    }
}
