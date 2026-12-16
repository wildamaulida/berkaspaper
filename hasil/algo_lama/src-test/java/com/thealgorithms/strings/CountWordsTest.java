package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class CountWordsTest {
    @ParameterizedTest
    @NullAndEmptySource
    void primaryCountTreatsNullAndEmptyAsZero(String input) {
        assertThat(CountWords.wordCount(input)).isZero();
    }

    @Test
    void countsWhitespaceSeparatedWordsAndSecondaryStripsPunctuation() {
        assertThat(CountWords.wordCount("  one\t two\nthree  ")).isEqualTo(3);
        assertThat(CountWords.wordCount("   ")).isEqualTo(1);
        assertThat(CountWords.secondaryWordCount("Hi, there! 42")).isEqualTo(3);
        assertThat(CountWords.secondaryWordCount("a--b")).isEqualTo(1);
        assertThat(CountWords.secondaryWordCount(null)).isZero();
    }
}
