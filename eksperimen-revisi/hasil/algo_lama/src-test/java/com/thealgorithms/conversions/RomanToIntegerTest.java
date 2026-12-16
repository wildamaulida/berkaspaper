package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class RomanToIntegerTest {
    @Test
    void shouldDecodeAdditiveAndSubtractiveNumeralsCaseInsensitively() {
        assertThat(RomanToInteger.romanToInt("III")).isEqualTo(3);
        assertThat(RomanToInteger.romanToInt("MCMXCIV")).isEqualTo(1994);
        assertThat(RomanToInteger.romanToInt("mmxxiv")).isEqualTo(2024);
        assertThat(RomanToInteger.romanToInt("")).isZero();
    }

    @Test
    void shouldRejectNullAndUnknownSymbolsWithExactMessages() {
        assertThatThrownBy(() -> RomanToInteger.romanToInt(null))
            .isInstanceOf(NullPointerException.class).hasMessage("Input cannot be null");
        assertThatThrownBy(() -> RomanToInteger.romanToInt("IXZ"))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Unknown Roman symbol: Z");
    }
}
