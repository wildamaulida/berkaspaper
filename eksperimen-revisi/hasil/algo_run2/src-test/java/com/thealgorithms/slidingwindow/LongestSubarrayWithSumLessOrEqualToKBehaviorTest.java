package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class LongestSubarrayWithSumLessOrEqualToKBehaviorTest {

    @Test
    void findsTheLongestWindowWithinTheSumLimit() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(
            new int[] {1, 2, 1, 0, 1, 1, 1}, 4)).isEqualTo(5);
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {2, -1, 4}, 4))
            .isEqualTo(2);
    }

    @Test
    void handlesEmptyInputExactBoundaryAndNoValidElement() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[0], 3)).isZero();
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {3}, 3)).isEqualTo(1);
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {5, 6}, 4)).isZero();
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {1}, -1)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void includesNegativeValuesWhenTheyBringTheWholeWindowUnderTheLimit() {
        assertThat(LongestSubarrayWithSumLessOrEqualToK.longestSubarrayWithSumLEK(new int[] {5, -10}, -4))
            .isEqualTo(2);
    }
}
