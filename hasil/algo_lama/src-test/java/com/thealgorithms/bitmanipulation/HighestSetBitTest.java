package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class HighestSetBitTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 15, 4095, Integer.MAX_VALUE})
    void matchesJdkLeadingZeroPosition(int value) {
        Optional<Integer> expected = value == 0 ? Optional.empty()
            : Optional.of(Integer.SIZE - 1 - Integer.numberOfLeadingZeros(value));
        assertThat(HighestSetBit.findHighestSetBit(value)).isEqualTo(expected);
    }

    @Test
    void exhaustivelyChecksNonNegativeDomainAndRejectsNegativeValues() {
        for (int value = 0; value <= 4095; value++) {
            assertThat(HighestSetBit.findHighestSetBit(value))
                .isEqualTo(value == 0 ? Optional.empty() : Optional.of(31 - Integer.numberOfLeadingZeros(value)));
        }
        for (int value : new int[] {-1, -2, Integer.MIN_VALUE}) {
            assertThatThrownBy(() -> HighestSetBit.findHighestSetBit(value))
                .isInstanceOf(IllegalArgumentException.class).hasMessage("Input cannot be negative");
        }
    }
}
