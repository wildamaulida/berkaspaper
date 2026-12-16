package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class AlphabeticalTest {

    @Test
    void recognizesNondecreasingLettersRegardlessOfCase() {
        assertThat(Alphabetical.isAlphabetical("aAbC")).isTrue();
        assertThat(Alphabetical.isAlphabetical("zxy")).isFalse();
    }

    @Test
    void rejectsBlankNullAndNonletterInput() {
        assertThat(Alphabetical.isAlphabetical(null)).isFalse();
        assertThat(Alphabetical.isAlphabetical(" \t")).isFalse();
        assertThat(Alphabetical.isAlphabetical("a-b")).isFalse();
    }
}
