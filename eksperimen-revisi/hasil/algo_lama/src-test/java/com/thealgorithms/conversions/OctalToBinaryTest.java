package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class OctalToBinaryTest {
    @Test
    void shouldConvertOctalNumbersAndSingleDigits() {
        assertThat(OctalToBinary.convertOctalToBinary(0)).isZero();
        assertThat(OctalToBinary.convertOctalToBinary(52)).isEqualTo(101010L);
        assertThat(OctalToBinary.convertOctalDigitToBinary(7)).isEqualTo(111L);
        assertThat(OctalToBinary.convertOctalDigitToBinary(3)).isEqualTo(11L);
    }
}
