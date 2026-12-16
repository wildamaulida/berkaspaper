package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MinSumKSizeSubarrayTest {
    @Test
    void findsMinimumForCanonicalSortedNegativeAndBoundaryWindows() {
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {2, 1, 5, 1, 3, 2}, 3)).isEqualTo(6);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1, 2, 3}, 3)).isEqualTo(6);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {-5, -2, -7}, 2)).isEqualTo(-9);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {4}, 1)).isEqualTo(4);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1, 2}, 0)).isZero();
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1, 2}, 3)).isEqualTo(-1);
    }

    @Test
    void seededWindowsMatchBruteForceWithoutMutatingInput() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = new int[1 + random.nextInt(12)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(31) - 15;
            }
            int width = 1 + random.nextInt(values.length);
            int[] original = values.clone();
            assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(values, width)).isEqualTo(bruteForce(values, width));
            assertThat(values).containsExactly(original);
        }
    }

    private static int bruteForce(int[] values, int width) {
        int minimum = Integer.MAX_VALUE;
        for (int start = 0; start <= values.length - width; start++) {
            int sum = 0;
            for (int i = start; i < start + width; i++) {
                sum += values[i];
            }
            minimum = Math.min(minimum, sum);
        }
        return minimum;
    }
}
