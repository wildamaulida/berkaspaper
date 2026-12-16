package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IntegerToRomanTest {
    @Test
    void convertsSubtractivesAndOrdinaryValues() {
        assertThat(IntegerToRoman.integerToRoman(1994)).isEqualTo("MCMXCIV");
        assertThat(IntegerToRoman.integerToRoman(49)).isEqualTo("XLIX");
        assertThat(IntegerToRoman.integerToRoman(8)).isEqualTo("VIII");
    }

    @Test
    void returnsEmptyForNonPositiveValues() {
        assertThat(IntegerToRoman.integerToRoman(0)).isEmpty();
        assertThat(IntegerToRoman.integerToRoman(-5)).isEmpty();
    }
}
