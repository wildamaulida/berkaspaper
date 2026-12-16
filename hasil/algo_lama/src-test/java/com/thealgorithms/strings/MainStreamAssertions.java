package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

final class MainStreamAssertions {
    private MainStreamAssertions() {
    }

    static void assertNoOutput(Runnable main) {
        PrintStream originalOut = System.out;
        PrintStream originalErr = System.err;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ByteArrayOutputStream error = new ByteArrayOutputStream();
        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8);
             PrintStream capturedErr = new PrintStream(error, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOut);
            System.setErr(capturedErr);
            main.run();
        } finally {
            System.setOut(originalOut);
            System.setErr(originalErr);
        }
        assertThat(output.toByteArray()).isEmpty();
        assertThat(error.toByteArray()).isEmpty();
    }
}
