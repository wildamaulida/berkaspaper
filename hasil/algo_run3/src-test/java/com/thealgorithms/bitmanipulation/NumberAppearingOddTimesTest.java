package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NumberAppearingOddTimesTest {
    @Test
    void findsTheOddFrequencyValueEvenWhenItIsNegative() {
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {1, 2, 1, 2, 3})).isEqualTo(3);
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {-7, 4, 4, -7, -7})).isEqualTo(-7);
    }

    @Test
    void returnsZeroForAnEmptyArray() {
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[0])).isZero();
    }
}
