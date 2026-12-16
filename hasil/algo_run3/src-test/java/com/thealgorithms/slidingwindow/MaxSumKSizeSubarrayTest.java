package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MaxSumKSizeSubarrayTest {

    @Test
    void findsMaximumFixedWindowSumIncludingNegativeWindows() {
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {2, 1, 5, 1, 3, 2}, 3)).isEqualTo(9);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {-8, -3, -6, -2}, 2)).isEqualTo(-8);
    }

    @Test
    void handlesSingleFullAndOversizedWindows() {
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {-4}, 1)).isEqualTo(-4);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {2, -1, 4}, 3)).isEqualTo(5);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {2, 3}, 3)).isEqualTo(-1);
        assertThat(MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[0], 1)).isEqualTo(-1);
    }

    @Test
    @Tag("suspected-bug")
    void zeroWindowSizeShouldBeRejected() {
        assertThatThrownBy(() -> MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1, -1}, 0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void negativeWindowSizeShouldBeRejected() {
        assertThatThrownBy(() -> MaxSumKSizeSubarray.maxSumKSizeSubarray(new int[] {1, 2}, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}
