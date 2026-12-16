package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class StrassenMatrixMultiplicationBehaviorTest {

    private final StrassenMatrixMultiplication subject = new StrassenMatrixMultiplication();

    @Test
    void multipliesEmptyOneByOneAndTwoByTwoMatrices() {
        assertThat(subject.multiply(new int[][] {{-3}}, new int[][] {{4}})[0]).containsExactly(-12);
        int[][] product = subject.multiply(new int[][] {{1, 2}, {3, 4}}, new int[][] {{5, 6}, {7, 8}});
        assertThat(product[0]).containsExactly(19, 22);
        assertThat(product[1]).containsExactly(43, 50);
    }

    @Test
    @Tag("suspected-bug")
    void multipliesEmptyMatricesToAnEmptyResult() {
        assertThat(subject.multiply(new int[0][0], new int[0][0])).isEmpty();
    }

    @Test
    void multipliesLargerMatricesAndPreservesIntegerOverflow() {
        int[][] identity = {{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}};
        int[][] matrix = {{2, -1, 0, 3}, {4, 5, 1, 0}, {-2, 2, 7, 1}, {0, 3, -4, 6}};
        int[][] product = subject.multiply(identity, matrix);
        for (int row = 0; row < matrix.length; row++) {
            assertThat(product[row]).containsExactly(matrix[row]);
        }
        assertThat(subject.multiply(new int[][] {{Integer.MAX_VALUE}}, new int[][] {{2}})[0]).containsExactly(-2);
    }

    @Test
    void addsAndSubtractsMatricesElementwiseWithIntegerOverflow() {
        int[][] sum = subject.add(new int[][] {{1, 2}, {3, 4}}, new int[][] {{5, 6}, {7, 8}});
        assertThat(sum[0]).containsExactly(6, 8);
        assertThat(sum[1]).containsExactly(10, 12);
        int[][] difference = subject.sub(new int[][] {{5, 6}, {7, 8}}, new int[][] {{1, 2}, {3, 4}});
        assertThat(difference[0]).containsExactly(4, 4);
        assertThat(difference[1]).containsExactly(4, 4);
        assertThat(subject.add(new int[][] {{Integer.MAX_VALUE}}, new int[][] {{1}})[0])
            .containsExactly(Integer.MIN_VALUE);
        assertThat(subject.sub(new int[][] {{Integer.MIN_VALUE}}, new int[][] {{1}})[0])
            .containsExactly(Integer.MAX_VALUE);
    }

    @Test
    void splitsAndJoinsMatrixQuadrants() {
        int[][] parent = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        int[][] quadrant = new int[2][2];
        subject.split(parent, quadrant, 2, 0);
        assertThat(quadrant[0]).containsExactly(9, 10);
        assertThat(quadrant[1]).containsExactly(13, 14);

        int[][] destination = new int[4][4];
        subject.join(quadrant, destination, 2, 0);
        assertThat(destination[2]).containsExactly(9, 10, 0, 0);
        assertThat(destination[3]).containsExactly(13, 14, 0, 0);
    }
}
