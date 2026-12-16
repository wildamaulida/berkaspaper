package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DecimalToHexadecimalTest {
    @Test
    void rendersHexadecimalWithoutLeadingZeros() {
        assertThat(DecimalToHexadecimal.decToHex(255)).isEqualTo("ff");
        assertThat(DecimalToHexadecimal.decToHex(16)).isEqualTo("10");
        assertThat(DecimalToHexadecimal.decToHex(0)).isEqualTo("0");
        assertThat(DecimalToHexadecimal.decToHex(-1)).isEqualTo("ffffffff");
    }
}
