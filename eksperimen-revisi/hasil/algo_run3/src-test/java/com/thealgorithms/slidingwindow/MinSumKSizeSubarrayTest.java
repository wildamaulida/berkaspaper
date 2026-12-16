package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinSumKSizeSubarrayTest {

    @Test
    void findsMinimumFixedWindowSumIncludingNegativeValues() {
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {2, 1, 5, 1, 3, 2}, 3)).isEqualTo(6);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {-8, -3, -6, -2}, 2)).isEqualTo(-11);
    }

    @Test
    void handlesSingleFullAndOversizedWindows() {
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {-4}, 1)).isEqualTo(-4);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {2, -1, 4}, 3)).isEqualTo(5);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {2, 3}, 3)).isEqualTo(-1);
        assertThat(MinSumKSizeSubarray.minSumKSizeSubarray(new int[0], 1)).isEqualTo(-1);
    }

    @Test
    @Tag("suspected-bug")
    void zeroWindowSizeShouldBeRejected() {
        assertThatThrownBy(() -> MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1, -1}, 0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void negativeWindowSizeShouldBeRejected() {
        assertThatThrownBy(() -> MinSumKSizeSubarray.minSumKSizeSubarray(new int[] {1, 2}, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}
