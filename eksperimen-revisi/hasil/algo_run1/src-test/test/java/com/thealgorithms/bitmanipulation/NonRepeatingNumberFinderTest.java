package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NonRepeatingNumberFinderTest {
    @Test
    void findsTheUniqueValueAndReturnsZeroForAnEmptyArray() {
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[] {2, 3, 5, 2, 3})).isEqualTo(5);
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[] {-4, 8, -4})).isEqualTo(8);
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[0])).isZero();
    }
}
