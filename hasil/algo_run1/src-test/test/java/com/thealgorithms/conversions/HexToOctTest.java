package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HexToOctTest {
    @Test
    void convertsHexadecimalThroughDecimalToOctal() {
        assertThat(HexToOct.hexToDecimal("ff")).isEqualTo(255);
        assertThat(HexToOct.decimalToOctal(83)).isEqualTo(123);
        assertThat(HexToOct.hexToOctal("FF")).isEqualTo(377);
        assertThat(HexToOct.hexToOctal("0")).isZero();
    }
}
