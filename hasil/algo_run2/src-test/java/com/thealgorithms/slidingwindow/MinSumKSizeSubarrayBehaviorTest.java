package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MinSumKSizeSubarrayBehaviorTest {

    @Test
    void returnsTheSmallestFixedWindowSumIncludingNegativeValues() {
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {3, -4, 2, -1, 5}, 2)).isEqualTo(-2);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {-8, -3, -5}, 2)).isEqualTo(-11);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {2, 2, 2}, 1)).isEqualTo(2);
    }

    @Test
    void handlesSingleWholeArrayAndInsufficientInputWindows() {
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {6}, 1)).isEqualTo(6);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1, -2, 3}, 3)).isEqualTo(2);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1, 2}, 3)).isEqualTo(-1);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[0], 1)).isEqualTo(-1);
    }
}
