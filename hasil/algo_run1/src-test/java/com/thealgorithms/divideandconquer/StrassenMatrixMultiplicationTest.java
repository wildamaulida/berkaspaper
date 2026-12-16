package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StrassenMatrixMultiplicationTest {

    private final StrassenMatrixMultiplication multiplication = new StrassenMatrixMultiplication();

    @Test
    void shouldMultiplySingleCellMatrices() {
        assertThat(multiplication.multiply(new int[][] {{-3}}, new int[][] {{4}})).isDeepEqualTo(new int[][] {{-12}});
    }

    @Test
    void shouldMultiplyTwoByTwoMatrices() {
        int[][] first = {{1, 2}, {3, 4}};
        int[][] second = {{5, 6}, {7, 8}};

        assertThat(multiplication.multiply(first, second))
            .isDeepEqualTo(new int[][] {{19, 22}, {43, 50}});
    }

    @Test
    void shouldMultiplyFourByFourMatricesAcrossRecursiveLevels() {
        int[][] diagonal = {
            {2, 0, 0, 0},
            {0, 3, 0, 0},
            {0, 0, 4, 0},
            {0, 0, 0, 5}
        };
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        assertThat(multiplication.multiply(diagonal, matrix))
            .isDeepEqualTo(new int[][] {
                {2, 4, 6, 8},
                {15, 18, 21, 24},
                {36, 40, 44, 48},
                {65, 70, 75, 80}
            });
    }

    @Test
    void shouldAddAndSubtractMatrices() {
        int[][] first = {{1, 2}, {3, 4}};
        int[][] second = {{5, 6}, {7, 8}};

        assertThat(multiplication.add(first, second)).isDeepEqualTo(new int[][] {{6, 8}, {10, 12}});
        assertThat(multiplication.sub(second, first)).isDeepEqualTo(new int[][] {{4, 4}, {4, 4}});
    }

    @Test
    void shouldSplitAndJoinMatrixQuadrants() {
        int[][] parent = {{1, 2}, {3, 4}};
        int[][] quadrant = new int[1][1];
        int[][] rebuilt = new int[2][2];

        multiplication.split(parent, quadrant, 1, 0);
        assertThat(quadrant).isDeepEqualTo(new int[][] {{3}});
        multiplication.join(quadrant, rebuilt, 1, 0);
        assertThat(rebuilt).isDeepEqualTo(new int[][] {{0, 0}, {3, 0}});
    }
}
