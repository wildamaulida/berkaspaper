package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class NQueensTests {
    @Test
    void returnsTheTwoFourQueenArrangements() {
        assertThat(NQueens.getNQueensArrangements(4)).containsExactly(
            List.of(".Q..", "...Q", "Q...", "..Q."),
            List.of("..Q.", "Q...", "...Q", ".Q.."));
    }

    @Test
    void handlesUnsatisfiableAndZeroSizedBoards() {
        assertThat(NQueens.getNQueensArrangements(2)).isEmpty();
        assertThat(NQueens.getNQueensArrangements(0)).containsExactly(List.of());
    }

    @Test
    void placeQueensPrintsEachArrangement() {
        String output = captureOutput(() -> NQueens.placeQueens(4));

        assertThat(output).isEqualTo(
            "Arrangement for placing 4 queens\n"
                + ".Q..\n...Q\nQ...\n..Q.\n\n"
                + "..Q.\nQ...\n...Q\n.Q..\n\n");
    }

    @Test
    void placeQueensExplainsWhenNoArrangementExists() {
        assertThat(captureOutput(() -> NQueens.placeQueens(2)))
            .isEqualTo(" no way to place 2 queens on board of size 2x2\n");
    }

    private static String captureOutput(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            action.run();
        } finally {
            System.setOut(original);
        }
        return output.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
