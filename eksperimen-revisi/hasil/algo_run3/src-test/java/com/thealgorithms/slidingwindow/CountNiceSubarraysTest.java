package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CountNiceSubarraysTest {

    @Test
    void countsSubarraysContainingExactlyKOddValues() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {1, 1, 2, 1, 1}, 3)).isEqualTo(2);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 4, 6}, 1)).isZero();
    }

    @Test
    void countsEvenExtensionsAndTreatsNegativeOddValuesAsOdd() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2, 2, 1, 2, 2}, 1)).isEqualTo(9);
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {0, -1, 2}, 1)).isEqualTo(4);
    }

    @Test
    void handlesEmptyInputAndMoreOddValuesThanAvailable() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[0], 1)).isZero();
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {1, 2, 3}, 3)).isZero();
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {1, 2, 3}, 4)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void zeroOddValuesShouldCountEvenOnlySubarrays() {
        assertThat(CountNiceSubarrays.countNiceSubarrays(new int[] {2}, 0)).isEqualTo(1);
    }
}
