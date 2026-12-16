package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class HexaDecimalToDecimalTest {

    @Test
    void convertsUppercaseAndLowercaseHexadecimal() {
        assertThat(HexaDecimalToDecimal.getHexaToDec("A1")).isEqualTo(161);
        assertThat(HexaDecimalToDecimal.getHexaToDec("ff")).isEqualTo(255);
    }

    @Test
    void rejectsNonHexadecimalCharacters() {
        assertThatThrownBy(() -> HexaDecimalToDecimal.getHexaToDec("2G")).isInstanceOf(IllegalArgumentException.class);
    }
}
