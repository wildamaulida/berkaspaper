package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CheckVowelsTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"rhythm", "sky"})
    void returnsFalseForNullEmptyAndConsonants(String input) {
        assertThat(CheckVowels.hasVowels(input)).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"apple", "AEIOU", "xYzA", "😀a"})
    void detectsAsciiVowelsWithoutBeingConfusedByOtherCharacters(String input) {
        assertThat(CheckVowels.hasVowels(input)).isTrue();
    }
}
