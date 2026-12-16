package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TurkishToLatinConversionTest {
    @Test
    void transliteratesUppercaseAndLowercaseTurkishLetters() {
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("İstanbul, ığdır, ŞÖĞÜÇ"))
            .isEqualTo("Istanbul, igdir, SOGUC");
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("plain text")).isEqualTo("plain text");
    }
}
