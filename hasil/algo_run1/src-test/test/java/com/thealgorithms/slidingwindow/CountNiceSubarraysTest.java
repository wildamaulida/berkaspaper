package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CountNiceSubarraysTest {
    @Test
    void countsSubarraysWithExactlyTheRequestedOddValues() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {1, 1, 2, 1, 1}, 3)).isEqualTo(2);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {-3, 2, -1, 4}, 1)).isEqualTo(6);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 4, 6}, 2)).isZero();
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[0], 1)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void countsZeroOddSubarrays() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 4, 6}, 0)).isEqualTo(6);
    }
}
