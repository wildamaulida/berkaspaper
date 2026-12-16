package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MinSumKSizeSubarrayTest {
    @Test
    void findsTheMinimumFixedSizeWindowSum() {
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {2, 3, 4, 1, 5}, 2)).isEqualTo(5);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {-8, -3, -6}, 2)).isEqualTo(-11);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {7, -2, 4}, 1)).isEqualTo(-2);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {7, -2, 4}, 3)).isEqualTo(9);
    }

    @Test
    void returnsMinusOneWhenTheArrayIsShorterThanTheWindow() {
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1}, 2)).isEqualTo(-1);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[0], 1)).isEqualTo(-1);
    }
}
