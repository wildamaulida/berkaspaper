package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class NQueensTest {
    @Test
    void returnsBothFourQueenArrangementsAndHandlesUnsatisfiableSizes() {
        assertThat(NQueens.getNQueensArrangements(4)).containsExactlyInAnyOrder(
            List.of(".Q..", "...Q", "Q...", "..Q."),
            List.of("..Q.", "Q...", "...Q", ".Q.."));
        assertThat(NQueens.getNQueensArrangements(1)).containsExactly(List.of("Q"));
        assertThat(NQueens.getNQueensArrangements(2)).isEmpty();
        assertThat(NQueens.getNQueensArrangements(3)).isEmpty();
        assertThat(NQueens.getNQueensArrangements(0)).containsExactly(List.of());
    }

    @Test
    void printsArrangementsAndTheNoSolutionMessage() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            NQueens.placeQueens(1);
            NQueens.placeQueens(2);
        } finally {
            System.setOut(originalOut);
        }

        assertThat(output.toString(StandardCharsets.UTF_8))
            .contains("Arrangement for placing 1 queens", "Q", "no way to place 2 queens");
    }
}
