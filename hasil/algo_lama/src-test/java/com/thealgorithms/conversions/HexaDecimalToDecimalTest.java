package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class HexaDecimalToDecimalTest {
    @Test
    void shouldMatchJdkParsingForCaseInsensitiveHexDigits() {
        for (String value : new String[] {"0", "A1", "ff", "7fffffff", "FFFFFFFF"}) {
            assertThat(HexaDecimalToDecimal.getHexaToDec(value))
                .isEqualTo((int) Long.parseLong(value, 16));
        }
    }

    @Test
    void shouldRejectInvalidCharactersWithExactMessage() {
        assertThatThrownBy(() -> HexaDecimalToDecimal.getHexaToDec("1G"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Invalid hexadecimal character: G");
        assertThatThrownBy(() -> HexaDecimalToDecimal.getHexaToDec(null))
            .isInstanceOf(NullPointerException.class);
    }
}
