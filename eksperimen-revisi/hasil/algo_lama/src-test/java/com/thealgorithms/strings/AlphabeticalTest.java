package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class AlphabeticalTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void rejectsNullEmptyAndBlankStrings(String input) {
        assertThat(Alphabetical.isAlphabetical(input)).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "A", "aab", "AbC", "éé"})
    void acceptsNondecreasingLettersCaseInsensitively(String input) {
        assertThat(Alphabetical.isAlphabetical(input)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"ba", "ab1", "a-b", "a😀"})
    void rejectsUnorderedOrNonletterCharacters(String input) {
        assertThat(Alphabetical.isAlphabetical(input)).isFalse();
    }
}
