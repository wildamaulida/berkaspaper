package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IntegerToRomanTest {

    @Test
    void formatsSubtractiveAndCompoundNumerals() {
        assertThat(IntegerToRoman.integerToRoman(4)).isEqualTo("IV");
        assertThat(IntegerToRoman.integerToRoman(944)).isEqualTo("CMXLIV");
        assertThat(IntegerToRoman.integerToRoman(1994)).isEqualTo("MCMXCIV");
    }

    @Test
    void returnsEmptyForNonPositiveValues() {
        assertThat(IntegerToRoman.integerToRoman(0)).isEmpty();
        assertThat(IntegerToRoman.integerToRoman(-1)).isEmpty();
    }
}
