package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class LongestSubarrayWithSumLessOrEqualToKTest {

    @Test
    void findsLongestValidSubarrayAndRespectsThreshold() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {1, 2, 1, 0, 1, 1, 0}, 4)).isEqualTo(5);
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {5, 1}, 0)).isZero();
    }

    @Test
    void supportsEmptySingletonAndNegativeValues() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[0], 0)).isZero();
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {-3}, -3)).isEqualTo(1);
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {-3}, -4)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void negativeValuesCanMakeAnEarlierShrunkWindowOptimal() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {5, -10, 5}, 0)).isEqualTo(3);
    }
}
