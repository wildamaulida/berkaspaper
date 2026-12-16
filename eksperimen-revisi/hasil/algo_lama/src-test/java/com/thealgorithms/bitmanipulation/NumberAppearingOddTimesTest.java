package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class NumberAppearingOddTimesTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void xorFindsTheOddOccurrence(int oddValue) {
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {7, oddValue, 7, oddValue, oddValue}))
            .isEqualTo(oddValue);
    }

    @Test
    void handlesSmallOddOccurrencesAndEmptyInput() {
        assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[0])).isZero();
        for (int oddValue = 0; oddValue <= 4095; oddValue++) {
            assertThat(NumberAppearingOddTimes.findOddOccurrence(new int[] {oddValue, 2, 2}))
                .isEqualTo(oddValue);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThatThrownBy(() -> NumberAppearingOddTimes.findOddOccurrence(null))
            .isInstanceOf(NullPointerException.class);
    }
}
