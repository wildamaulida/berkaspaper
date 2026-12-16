package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class IsogramTest {
    @ParameterizedTest
    @NullAndEmptySource
    void bothDefinitionsAcceptNullAndEmpty(String input) {
        assertThat(Isogram.isAlphabeticIsogram(input)).isTrue();
        assertThat(Isogram.isFullIsogram(input)).isTrue();
    }

    @Test
    void distinguishesRepeatedLettersAndDocumentsDifferentCharacterPolicies() {
        assertThat(Isogram.isAlphabeticIsogram("Dermatoglyphics")).isTrue();
        assertThat(Isogram.isAlphabeticIsogram("hello")).isFalse();
        assertThat(Isogram.isFullIsogram("hello")).isFalse();
        assertThat(Isogram.isFullIsogram("a!")).isTrue();
        assertThatThrownBy(() -> Isogram.isAlphabeticIsogram("a!"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input contains non-alphabetic character: '!'");
    }
}
