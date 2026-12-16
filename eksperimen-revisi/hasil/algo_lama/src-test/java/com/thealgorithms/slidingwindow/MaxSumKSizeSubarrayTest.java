package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MaxSumKSizeSubarrayTest {
    @Test
    void findsMaximumForCanonicalSortedNegativeAndBoundaryWindows() {
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {2, 1, 5, 1, 3, 2}, 3)).isEqualTo(9);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1, 2, 3}, 3)).isEqualTo(6);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {-5, -2, -7}, 2)).isEqualTo(-7);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {4}, 1)).isEqualTo(4);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1, 2}, 0)).isZero();
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1, 2}, 3)).isEqualTo(-1);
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
            assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(values, width)).isEqualTo(bruteForce(values, width, true));
            assertThat(values).containsExactly(original);
        }
    }

    @Test
    void nullArrayThrowsExactNullPointerException() {
        assertThatThrownBy(() -> MaxSumKSizeSubarray.maxSumKSizeSubarray(null, 1)).isInstanceOf(NullPointerException.class);
    }

    private static int bruteForce(int[] values, int width, boolean maximum) {
        int result = maximum ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (int start = 0; start <= values.length - width; start++) {
            int sum = 0;
            for (int i = start; i < start + width; i++) {
                sum += values[i];
            }
            result = maximum ? Math.max(result, sum) : Math.min(result, sum);
        }
        return result;
    }
}
