package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class IntegerToEnglishTest {
    @Test
    void convertsZeroHundredsAndCompoundValues() {
        assertThat(IntegerToEnglish.integerToEnglishWords(0)).isEqualTo("Zero");
        assertThat(IntegerToEnglish.integerToEnglishWords(42)).isEqualTo("Forty Two");
        assertThat(IntegerToEnglish.integerToEnglishWords(19)).isEqualTo("Nineteen");
        assertThat(IntegerToEnglish.integerToEnglishWords(100)).isEqualTo("One Hundred");
        assertThat(IntegerToEnglish.integerToEnglishWords(305)).isEqualTo("Three Hundred Five");
        assertThat(IntegerToEnglish.integerToEnglishWords(1001)).isEqualTo("One Thousand One");
        assertThat(IntegerToEnglish.integerToEnglishWords(12345)).isEqualTo("Twelve Thousand Three Hundred Forty Five");
    }

    @Test
    void convertsLargestSupportedInteger() {
        assertThat(IntegerToEnglish.integerToEnglishWords(Integer.MAX_VALUE))
            .isEqualTo("Two Billion One Hundred Forty Seven Million Four Hundred Eighty Three Thousand Six Hundred Forty Seven");
    }

    @ParameterizedTest
    @CsvSource({"20, Twenty", "30, Thirty", "90, Ninety"})
    void convertsExactTens(int number, String expected) {
        assertThat(IntegerToEnglish.integerToEnglishWords(number)).isEqualTo(expected);
    }
}
