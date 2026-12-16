package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class DecimalToOctalTest {
    @Test
    void shouldMatchJdkOctalFormattingForSupportedValues() {
        for (int value : new int[] {0, 1, 7, 8, 64, 12345}) {
            assertThat(DecimalToOctal.convertToOctal(value))
                .isEqualTo(Integer.parseInt(Integer.toString(value, 8)));
        }
    }

    @Test
    void shouldRejectNegativeValuesWithExactMessage() {
        assertThatThrownBy(() -> DecimalToOctal.convertToOctal(-1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Decimal number cannot be negative.");
    }
}
