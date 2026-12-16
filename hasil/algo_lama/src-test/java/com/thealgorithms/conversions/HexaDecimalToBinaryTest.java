package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class HexaDecimalToBinaryTest {
    private final HexaDecimalToBinary converter = new HexaDecimalToBinary();

    @Test
    void shouldConvertHexadecimalAndPadToAtLeastOneByte() {
        assertThat(converter.convert("A1")).isEqualTo("10100001");
        assertThat(converter.convert("1")).isEqualTo("00000001");
        assertThat(converter.convert("000")).isEqualTo("00000000");
        assertThat(converter.completeDigits("101010101")).isEqualTo("101010101");
    }

    @Test
    void shouldUseJdkNumberFormatErrorsForInvalidHexInput() {
        assertThatThrownBy(() -> converter.convert("G"))
            .isInstanceOf(NumberFormatException.class);
        assertThatThrownBy(() -> converter.convert(null))
            .isInstanceOf(NumberFormatException.class);
    }
}
