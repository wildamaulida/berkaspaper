package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HexToOctTest {

    @Test
    void convertsHexadecimalThroughDecimalToOctal() {
        assertThat(HexToOct.hexToDecimal("1a3")).isEqualTo(419);
        assertThat(HexToOct.decimalToOctal(83)).isEqualTo(123);
        assertThat(HexToOct.hexToOctal("1A3")).isEqualTo(643);
        assertThat(HexToOct.hexToOctal("0")).isZero();
    }
}
