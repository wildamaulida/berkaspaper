package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Test;

class HexaDecimalToBinaryTest {
    private final HexaDecimalToBinary converter = new HexaDecimalToBinary();

    @Test
    void convertsHexadecimalAndPadsToOneByte() {
        assertThat(converter.convert("A1")).isEqualTo("10100001");
        assertThat(converter.convert("1")).isEqualTo("00000001");
        assertThat(converter.completeDigits("101")).isEqualTo("00000101");
        assertThat(converter.completeDigits("101010101")).isEqualTo("101010101");
    }

    @Test
    void rejectsInvalidHexadecimal() {
        assertThatExceptionOfType(NumberFormatException.class).isThrownBy(() -> converter.convert("GG"));
    }
}
