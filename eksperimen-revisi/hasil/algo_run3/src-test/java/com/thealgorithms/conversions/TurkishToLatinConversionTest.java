package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TurkishToLatinConversionTest {

    @Test
    void transliteratesTurkishLettersAndLeavesOtherTextUntouched() {
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("ıİüÜöÖşŞçÇğĞ"))
            .isEqualTo("iIuUoOsScCgG");
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("Merhaba!"))
            .isEqualTo("Merhaba!");
    }
}
