package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DecimalToHexadecimalTest {

    @Test
    void emitsCompactLowercaseHexIncludingTwoComplementIntegers() {
        assertThat(DecimalToHexadecimal.decToHex(0)).isEqualTo("0");
        assertThat(DecimalToHexadecimal.decToHex(255)).isEqualTo("ff");
        assertThat(DecimalToHexadecimal.decToHex(Integer.MIN_VALUE)).isEqualTo("80000000");
        assertThat(DecimalToHexadecimal.decToHex(-1)).isEqualTo("ffffffff");
    }
}
