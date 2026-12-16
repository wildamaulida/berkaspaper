package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CountWordsTest {

    @Test
    void countsWhitespaceSeparatedWordsAndStripsPunctuationInSecondaryMode() {
        assertThat(CountWords.wordCount("  one\t two\nthree  ")).isEqualTo(3);
        assertThat(CountWords.wordCount("")).isZero();
        assertThat(CountWords.secondaryWordCount("Hello, world! 42")).isEqualTo(3);
        assertThat(CountWords.secondaryWordCount(null)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void whitespaceOnlyInputContainsNoWords() {
        assertThat(CountWords.wordCount(" \t\n")).isZero();
    }
}
