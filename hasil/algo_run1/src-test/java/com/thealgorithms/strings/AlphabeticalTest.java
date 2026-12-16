package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class AlphabeticalTest {
    @Test
    void checksCaseInsensitiveNonDecreasingLetterOrder() {
        assertThat(Alphabetical.isAlphabetical("aAbc")).isTrue();
        assertThat(Alphabetical.isAlphabetical("zyx")).isFalse();
    }

    @Test
    void rejectsBlankAndNonLetterInputs() {
        assertThat(Alphabetical.isAlphabetical(null)).isFalse();
        assertThat(Alphabetical.isAlphabetical(" \t")).isFalse();
        assertThat(Alphabetical.isAlphabetical("a1")).isFalse();
    }
}
