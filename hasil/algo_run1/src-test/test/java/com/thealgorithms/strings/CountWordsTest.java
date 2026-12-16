package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CountWordsTest {
    @Test
    void countsWhitespaceSeparatedWordsAndStripsPunctuation() {
        assertThat(CountWords.wordCount("  one\t two\nthree ")).isEqualTo(3);
        assertThat(CountWords.wordCount("")).isZero();
        assertThat(CountWords.wordCount(null)).isZero();
        assertThat(CountWords.secondaryWordCount("Hi, there! 42")).isEqualTo(3);
        assertThat(CountWords.secondaryWordCount(null)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void whitespaceOnlyInputContainsNoWords() {
        assertThat(CountWords.wordCount(" \t\n")).isZero();
    }
}
