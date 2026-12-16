package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NumberAppearingOddTimesTest {
    @Test
    void findsTheOddOccurrenceIncludingNegativeValues() {
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {1, 2, 1, 2, 3})).isEqualTo(3);
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {-7, 4, 4})).isEqualTo(-7);
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[0])).isZero();
    }
}
