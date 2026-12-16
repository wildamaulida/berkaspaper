package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class HexToOctTest {
    @Test
    void shouldConvertHexadecimalToDecimalAndOctal() {
        assertThat(HexToOct.hexToDecimal("A1")).isEqualTo(161);
        assertThat(HexToOct.hexToDecimal("ff")).isEqualTo(255);
        assertThat(HexToOct.decimalToOctal(0)).isZero();
        assertThat(HexToOct.decimalToOctal(255)).isEqualTo(377);
        assertThat(HexToOct.hexToOctal("FF")).isEqualTo(377);
    }
}
