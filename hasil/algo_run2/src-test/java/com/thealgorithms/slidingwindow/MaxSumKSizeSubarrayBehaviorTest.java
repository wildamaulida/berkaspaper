package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MaxSumKSizeSubarrayBehaviorTest {

    @Test
    void returnsTheLargestFixedWindowSumIncludingNegativeValues() {
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {2, 1, 5, 1, 3, 2}, 3)).isEqualTo(9);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {-8, -3, -5}, 2)).isEqualTo(-8);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {2, 2, 2}, 1)).isEqualTo(2);
    }

    @Test
    void handlesSingleWholeArrayAndInsufficientInputWindows() {
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {6}, 1)).isEqualTo(6);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1, -2, 3}, 3)).isEqualTo(2);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1, 2}, 3)).isEqualTo(-1);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[0], 1)).isEqualTo(-1);
    }
}
