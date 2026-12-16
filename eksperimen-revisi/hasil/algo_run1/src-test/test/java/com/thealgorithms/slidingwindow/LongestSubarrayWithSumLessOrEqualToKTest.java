package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class LongestSubarrayWithSumLessOrEqualToKTest {
    @Test
    void findsTheLongestWindowWithinTheSumLimit() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {1, 2, 1, 0, 1, 1, 0}, 4)).isEqualTo(5);
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {5, 1, 3}, 2)).isEqualTo(1);
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {1, 2}, 0)).isZero();
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[0], 4)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void accountsForNegativeValuesThatCanRestoreAValidWindow() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {5, -10}, -2)).isEqualTo(2);
    }
}
