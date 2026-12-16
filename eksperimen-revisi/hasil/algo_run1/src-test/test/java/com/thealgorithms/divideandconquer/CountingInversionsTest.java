package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountingInversionsTest {

    @Test
    void shouldCountAllInversionsInReverseOrderedInputAndSortIt() {
        int[] values = {4, 3, 2, 1};

        assertThat(CountingInversions.countInversions(values)).isEqualTo(6);
        assertThat(values).containsExactly(1, 2, 3, 4);
    }

    @Test
    void shouldCountOnlyStrictlyGreaterPairs() {
        int[] values = {2, 2, 1, 1};

        assertThat(CountingInversions.countInversions(values)).isEqualTo(4);
        assertThat(values).containsExactly(1, 1, 2, 2);
    }

    @Test
    void shouldReturnZeroForAlreadySortedSingleAndEmptyInputs() {
        int[] sortedValues = {1, 2, 3, 4};

        assertThat(CountingInversions.countInversions(sortedValues)).isZero();
        assertThat(CountingInversions.countInversions(new int[] {7})).isZero();
        assertThat(CountingInversions.countInversions(new int[0])).isZero();
    }
}
