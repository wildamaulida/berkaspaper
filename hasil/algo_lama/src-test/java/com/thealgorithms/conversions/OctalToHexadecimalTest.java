package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class OctalToHexadecimalTest {
    @Test
    void shouldConvertOctalDecimalAndHexValues() {
        assertThat(OctalToHexadecimal.octalToDecimal("17")).isEqualTo(15);
        assertThat(OctalToHexadecimal.decimalToHexadecimal(255)).isEqualTo("FF");
        assertThat(OctalToHexadecimal.decimalToHexadecimal(0)).isEqualTo("0");
        assertThat(OctalToHexadecimal.decimalToHexadecimal(64)).isEqualTo("40");
    }

    @Test
    void shouldRejectMissingAndInvalidOctalInputWithExactMessages() {
        assertThatThrownBy(() -> OctalToHexadecimal.octalToDecimal(""))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input cannot be null or empty");
        assertThatThrownBy(() -> OctalToHexadecimal.octalToDecimal(null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input cannot be null or empty");
        assertThatThrownBy(() -> OctalToHexadecimal.octalToDecimal("8"))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Incorrect octal digit: 8");
    }
}
