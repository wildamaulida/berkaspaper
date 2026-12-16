package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class NQueensTest {
    @Test
    void returnsAllFourQueenArrangements() {
        assertThat(NQueens.getNQueensArrangements(4)).containsExactlyInAnyOrder(
            List.of(".Q..", "...Q", "Q...", "..Q."),
            List.of("..Q.", "Q...", "...Q", ".Q.."));
    }

    @Test
    void handlesZeroOneAndUnsolvableBoardSizes() {
        assertThat(NQueens.getNQueensArrangements(0)).containsExactly(List.of());
        assertThat(NQueens.getNQueensArrangements(1)).containsExactly(List.of("Q"));
        assertThat(NQueens.getNQueensArrangements(2)).isEmpty();
        assertThat(NQueens.getNQueensArrangements(3)).isEmpty();
    }

    @Test
    void placeQueensPrintsArrangementsAndNoSolutionMessage() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            NQueens.placeQueens(1);
            NQueens.placeQueens(2);
        } finally {
            System.setOut(originalOut);
        }

        String newline = System.lineSeparator();
        assertThat(output.toString(StandardCharsets.UTF_8))
            .isEqualTo("Arrangement for placing 1 queens" + newline + "Q" + newline + newline + " no way to place 2 queens on board of size 2x2" + newline);
    }
}
