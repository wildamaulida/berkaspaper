package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class NQueensTest {
    @Test
    @Timeout(3)
    void matchesKnownSolutionCountsAndValidatesEveryBoard() {
        assertSolutions(0, 1);
        assertSolutions(1, 1);
        assertSolutions(2, 0);
        assertSolutions(3, 0);
        assertSolutions(4, 2);
        assertSolutions(5, 10);
    }

    private static void assertSolutions(int size, int expectedCount) {
        List<List<String>> solutions = NQueens.getNQueensArrangements(size);
        assertThat(solutions).hasSize(expectedCount);
        assertThat(new HashSet<>(solutions)).hasSameSizeAs(solutions);
        assertThat(solutions).allSatisfy(board -> {
            assertThat(board).hasSize(size);
            for (String row : board) {
                assertThat(row).hasSize(size);
                assertThat(row.chars().filter(character -> character == 'Q').count()).isEqualTo(1);
            }
            for (int first = 0; first < size; first++) {
                for (int second = first + 1; second < size; second++) {
                    int firstColumn = board.get(first).indexOf('Q');
                    int secondColumn = board.get(second).indexOf('Q');
                    assertThat(firstColumn).isNotEqualTo(secondColumn);
                    assertThat(Math.abs(first - second)).isNotEqualTo(Math.abs(firstColumn - secondColumn));
                }
            }
        });
    }
}
