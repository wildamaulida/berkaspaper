package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class LongestSubarrayWithSumLessOrEqualToKTest {
    @Test
    void handlesEmptySingletonSortedAndNegativeThresholdCases() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[0], 2)).isZero();
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {3}, 2)).isZero();
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {1, 2, 3}, 3)).isEqualTo(2);
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {1, 2}, -1)).isZero();
    }

    @Test
    void seededNonnegativeArraysMatchBruteForceWithoutMutation() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = new int[random.nextInt(12)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(8);
            }
            int threshold = random.nextInt(25) - 2;
            int[] original = values.clone();
            assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(values, threshold))
                .isEqualTo(bruteForce(values, threshold));
            assertThat(values).containsExactly(original);
        }
    }

    @Test
    @Tag("suspected-bug")
    void supportsNegativeElementsByBruteForceDefinition() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {-1, 3, -1}, 1)).isEqualTo(3);
    }

    @Test
    void nullArrayThrowsExactNullPointerException() {
        assertThatThrownBy(() -> LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(null, 1))
            .isInstanceOf(NullPointerException.class);
    }

    private static int bruteForce(int[] values, int threshold) {
        int longest = 0;
        for (int start = 0; start < values.length; start++) {
            int sum = 0;
            for (int end = start; end < values.length; end++) {
                sum += values[end];
                if (sum <= threshold) {
                    longest = Math.max(longest, end - start + 1);
                }
            }
        }
        return longest;
    }
}
