package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class CountingInversionsTest {
    @Test
    void shouldMatchQuadraticOracleAcrossBoundariesAndDuplicates() {
        int[][] examples = {{}, {7}, {1, 2, 3}, {3, 2, 1}, {2, 2, 1}, {-1, 4, -3, 4, 0}, {Integer.MAX_VALUE, Integer.MIN_VALUE}};
        for (int[] example : examples) {
            int[] input = example.clone();

            assertThat(CountingInversions.countInversions(input)).isEqualTo(countBruteForce(example));
            assertThat(input).isSorted();
        }
    }

    @Test
    void shouldReturnZeroForAnEmptyArray() {
        assertThat(CountingInversions.countInversions(new int[0])).isZero();
    }

    @Test
    void shouldRejectNullInput() {
        assertThatThrownBy(() -> CountingInversions.countInversions(null)).isInstanceOf(NullPointerException.class);
    }

    private static int countBruteForce(int[] values) {
        int inversions = 0;
        for (int first = 0; first < values.length; first++) {
            for (int second = first + 1; second < values.length; second++) {
                if (values[first] > values[second]) {
                    inversions++;
                }
            }
        }
        return inversions;
    }
}
