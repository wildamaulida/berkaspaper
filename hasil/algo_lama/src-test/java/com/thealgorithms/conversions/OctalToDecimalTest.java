package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class OctalToDecimalTest {
    @Test
    void shouldMatchJdkOctalParsing() {
        for (String octal : new String[] {"0", "7", "10", "123", "177777"}) {
            assertThat(OctalToDecimal.convertOctalToDecimal(octal)).isEqualTo(Integer.parseInt(octal, 8));
        }
    }

    @Test
    void shouldRejectNullEmptyAndInvalidDigitsWithExactMessages() {
        assertThatThrownBy(() -> OctalToDecimal.convertOctalToDecimal(null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input cannot be null or empty");
        assertThatThrownBy(() -> OctalToDecimal.convertOctalToDecimal(""))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input cannot be null or empty");
        assertThatThrownBy(() -> OctalToDecimal.convertOctalToDecimal("18"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Incorrect input: Expecting an octal number (digits 0-7)");
    }
}
