package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class OctalToBinaryTest {
    @Test
    void convertsOctalDigitsToBinary() {
        assertThat(OctalToBinary.convertOctalToBinary(52)).isEqualTo(101010);
        assertThat(OctalToBinary.convertOctalToBinary(0)).isZero();
        assertThat(OctalToBinary.convertOctalDigitToBinary(7)).isEqualTo(111);
        assertThat(OctalToBinary.convertOctalDigitToBinary(0)).isZero();
    }
}
