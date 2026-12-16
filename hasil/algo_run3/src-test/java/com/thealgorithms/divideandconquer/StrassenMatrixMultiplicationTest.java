package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class StrassenMatrixMultiplicationTest {
    private final StrassenMatrixMultiplication multiplication = new StrassenMatrixMultiplication();

    @Test
    void multipliesOneByOneAndTwoByTwoMatrices() {
        assertThat(multiplication.multiply(new int[][] {{-3}}, new int[][] {{4}})).isEqualTo(new int[][] {{-12}});
        assertThat(multiplication.multiply(new int[][] {{1, 2}, {3, 4}}, new int[][] {{5, 6}, {7, 8}}))
            .isEqualTo(new int[][] {{19, 22}, {43, 50}});
    }

    @Test
    void addsSubtractsSplitsAndJoinsMatrices() {
        int[][] first = {{1, 2}, {3, 4}};
        int[][] second = {{5, 6}, {7, 8}};
        assertThat(multiplication.add(first, second)).isEqualTo(new int[][] {{6, 8}, {10, 12}});
        assertThat(multiplication.sub(second, first)).isEqualTo(new int[][] {{4, 4}, {4, 4}});

        int[][] child = new int[1][1];
        multiplication.split(first, child, 1, 0);
        assertThat(child).isEqualTo(new int[][] {{3}});
        int[][] parent = new int[2][2];
        multiplication.join(child, parent, 0, 1);
        assertThat(parent).isEqualTo(new int[][] {{0, 3}, {0, 0}});
    }

    @Test
    @Tag("suspected-bug")
    void multipliesOddSizedMatricesWithoutDroppingRowsOrColumns() {
        int[][] first = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] second = {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}};

        assertThat(multiplication.multiply(first, second))
            .isEqualTo(new int[][] {{30, 24, 18}, {84, 69, 54}, {138, 114, 90}});
    }
}
