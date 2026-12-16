package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NonRepeatingNumberFinderTest {
    @Test
    void findsTheValueThatAppearsOnce() {
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[] {2, 3, 5, 2, 3})).isEqualTo(5);
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[] {-4})).isEqualTo(-4);
    }

    @Test
    void returnsZeroForAnEmptyArray() {
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[0])).isZero();
    }
}
