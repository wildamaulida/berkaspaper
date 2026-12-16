package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class StrassenMatrixMultiplicationTest {
    private final StrassenMatrixMultiplication algorithm = new StrassenMatrixMultiplication();

    @Test
    void shouldMultiplyBaseAndRecursiveSquareMatricesAgainstNaiveOracle() {
        int[][][] matrices = {
            {{-3}}, {{1, 2}, {3, 4}}, {{1, 0, 2, -1}, {3, 1, 0, 2}, {-2, 4, 1, 0}, {0, 3, 5, 2}}
        };
        int[][][] rightMatrices = {
            {{4}}, {{5, 6}, {7, 8}}, {{2, 1, 0, 3}, {-1, 2, 4, 0}, {3, 0, 1, -2}, {1, 5, 2, 1}}
        };
        for (int index = 0; index < matrices.length; index++) {
            assertThat(algorithm.multiply(matrices[index], rightMatrices[index])).isDeepEqualTo(naiveMultiply(matrices[index], rightMatrices[index]));
        }
    }

    @Test
    void shouldAddAndSubtractMatricesElementwise() {
        int[][] first = {{1, -2}, {3, 4}};
        int[][] second = {{5, 6}, {-7, 8}};

        assertThat(algorithm.add(first, second)).isDeepEqualTo(new int[][] {{6, 4}, {-4, 12}});
        assertThat(algorithm.sub(first, second)).isDeepEqualTo(new int[][] {{-4, -8}, {10, -4}});
    }

    @Test
    void shouldSplitAndJoinQuadrantsAtBoundaryOffsets() {
        int[][] source = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        int[][] quadrant = new int[2][2];
        algorithm.split(source, quadrant, 2, 2);
        assertThat(quadrant).isDeepEqualTo(new int[][] {{11, 12}, {15, 16}});

        int[][] destination = new int[4][4];
        algorithm.join(quadrant, destination, 2, 2);
        assertThat(destination).isDeepEqualTo(new int[][] {{0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 11, 12}, {0, 0, 15, 16}});
    }

    private static int[][] naiveMultiply(int[][] first, int[][] second) {
        int[][] product = new int[first.length][first.length];
        for (int row = 0; row < first.length; row++) {
            for (int column = 0; column < first.length; column++) {
                for (int inner = 0; inner < first.length; inner++) {
                    product[row][column] += first[row][inner] * second[inner][column];
                }
            }
        }
        return product;
    }
}
