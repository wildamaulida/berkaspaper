package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CountNiceSubarraysBehaviorTest {

    @Test
    void countsSubarraysWithExactlyTheRequestedNumberOfOdds() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {1, 1, 2, 1, 1}, 3)).isEqualTo(2);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 1, 4, 3, 6}, 1)).isEqualTo(8);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {1, 1, 1}, 2)).isEqualTo(2);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {-3, 2, -1}, 1)).isEqualTo(4);
    }

    @Test
    void handlesEmptySingletonAndNoMatchingSubarrays() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[0], 1)).isZero();
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {3}, 1)).isEqualTo(1);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 4, 6}, 1)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void countsAllEvenSubarraysWhenZeroOddsAreRequested() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 4}, 0)).isEqualTo(3);
    }
}
