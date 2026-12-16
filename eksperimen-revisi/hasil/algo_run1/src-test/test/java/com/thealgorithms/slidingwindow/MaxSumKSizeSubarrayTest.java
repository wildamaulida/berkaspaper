package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MaxSumKSizeSubarrayTest {
    @Test
    void findsTheMaximumFixedSizeWindowSum() {
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {2, 3, 4, 1, 5}, 2)).isEqualTo(7);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {-8, -3, -6}, 2)).isEqualTo(-9);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {7, -2, 4}, 1)).isEqualTo(7);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {7, -2, 4}, 3)).isEqualTo(9);
    }

    @Test
    void returnsMinusOneWhenTheArrayIsShorterThanTheWindow() {
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1}, 2)).isEqualTo(-1);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[0], 1)).isEqualTo(-1);
    }
}
