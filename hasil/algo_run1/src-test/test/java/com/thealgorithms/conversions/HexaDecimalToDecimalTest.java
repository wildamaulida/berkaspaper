package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class HexaDecimalToDecimalTest {
    @Test
    void convertsHexadecimalDigitsInEitherCase() {
        assertThat(HexaDecimalToDecimal.getHexaToDec("A1")).isEqualTo(161);
        assertThat(HexaDecimalToDecimal.getHexaToDec("ff")).isEqualTo(255);
        assertThat(HexaDecimalToDecimal.getHexaToDec("0")).isZero();
    }

    @Test
    void rejectsInvalidHexadecimalCharacters() {
        assertThatIllegalArgumentException().isThrownBy(() -> HexaDecimalToDecimal.getHexaToDec("1G"));
    }
}
