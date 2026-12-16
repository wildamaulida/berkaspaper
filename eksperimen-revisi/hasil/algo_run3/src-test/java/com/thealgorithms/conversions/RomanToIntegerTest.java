package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RomanToIntegerTest {

    @Test
    void parsesAdditiveSubtractiveAndLowercaseForms() {
        assertThat(RomanToInteger.romanToInt("MMXXIV")).isEqualTo(2024);
        assertThat(RomanToInteger.romanToInt("MCMXCIV")).isEqualTo(1994);
        assertThat(RomanToInteger.romanToInt("iv")).isEqualTo(4);
        assertThat(RomanToInteger.romanToInt("")).isZero();
    }

    @Test
    void rejectsUnknownSymbolsAndNull() {
        assertThatThrownBy(() -> RomanToInteger.romanToInt("XQ")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RomanToInteger.romanToInt(null)).isInstanceOf(NullPointerException.class);
    }
}
