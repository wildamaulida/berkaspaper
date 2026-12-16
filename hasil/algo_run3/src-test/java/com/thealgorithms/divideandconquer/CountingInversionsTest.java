package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountingInversionsTest {
    @Test
    void countsInversionsAndSortsTheInputArray() {
        int[] values = {2, 4, 1, 3, 5};

        assertThat(CountingInversions.countInversions(values)).isEqualTo(3);
        assertThat(values).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void handlesEmptySortedDuplicateAndDescendingArrays() {
        assertThat(CountingInversions.countInversions(new int[0])).isZero();
        assertThat(CountingInversions.countInversions(new int[] {7})).isZero();
        assertThat(CountingInversions.countInversions(new int[] {-1, -1, 2, 2})).isZero();
        assertThat(CountingInversions.countInversions(new int[] {4, 3, 2, 1})).isEqualTo(6);
    }
}
