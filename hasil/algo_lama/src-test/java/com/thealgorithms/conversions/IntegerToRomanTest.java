package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class IntegerToRomanTest {
    @Test
    void shouldTranslateSubtractiveAndBoundaryValues() {
        assertThat(IntegerToRoman.integerToRoman(1)).isEqualTo("I");
        assertThat(IntegerToRoman.integerToRoman(4)).isEqualTo("IV");
        assertThat(IntegerToRoman.integerToRoman(1994)).isEqualTo("MCMXCIV");
        assertThat(IntegerToRoman.integerToRoman(3999)).isEqualTo("MMMCMXCIX");
        assertThat(IntegerToRoman.integerToRoman(4000)).isEqualTo("MMMM");
    }

    @Test
    void shouldReturnEmptyStringForNonPositiveValues() {
        assertThat(IntegerToRoman.integerToRoman(0)).isEmpty();
        assertThat(IntegerToRoman.integerToRoman(-10)).isEmpty();
    }
}
