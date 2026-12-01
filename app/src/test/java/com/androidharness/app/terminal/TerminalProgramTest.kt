package com.androidharness.app.terminal

import org.junit.Assert.*
import org.junit.Test

class TerminalProgramTest {
    @Test fun shellKeepsOriginalSession() {
        assertEquals("/workspace", TerminalProgram.SHELL.sessionKey("/workspace"))
        assertEquals(listOf("/bash", "--rcfile", "/rc", "-i"), TerminalProgram.SHELL.bashArguments("/bash", "/rc"))
    }

    @Test fun agentSessionsAreIndependent() {
        val keys = TerminalProgram.entries.flatMap { program ->
            listOf(program.sessionKey("/first"), program.sessionKey("/second"))
        }
        assertEquals(keys.size, keys.toSet().size)
    }

    @Test fun agentLaunchChecksExecutable() {
        for (program in TerminalProgram.entries.filter { it.executable != null }) {
            val args = program.bashArguments("/bash", "/rc")
            assertEquals("-c", args[4])
            assertTrue(args.last().contains("command -v " + program.executable))
            assertTrue(args.last().contains("exit 127"))
        }
    }
}
