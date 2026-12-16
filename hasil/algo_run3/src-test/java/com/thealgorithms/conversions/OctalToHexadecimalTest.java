package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class OctalToHexadecimalTest {

    @Test
    void convertsOctalToDecimalAndDecimalToHexadecimal() {
        assertThat(OctalToHexadecimal.octalToDecimal("17")).isEqualTo(15);
        assertThat(OctalToHexadecimal.decimalToHexadecimal(255)).isEqualTo("FF");
        assertThat(OctalToHexadecimal.decimalToHexadecimal(0)).isEqualTo("0");
    }

    @Test
    void rejectsInvalidOctalDigits() {
        assertThatThrownBy(() -> OctalToHexadecimal.octalToDecimal("8")).isInstanceOf(IllegalArgumentException.class);
    }
}
