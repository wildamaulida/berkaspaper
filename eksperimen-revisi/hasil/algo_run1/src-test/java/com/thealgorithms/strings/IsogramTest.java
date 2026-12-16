package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class IsogramTest {
    @Test
    void checksUniqueLettersAndRepeatedLetters() {
        assertThat(Isogram.isAlphabeticIsogram("Dermatoglyphics")).isTrue();
        assertThat(Isogram.isAlphabeticIsogram("hello")).isFalse();
        assertThat(Isogram.isAlphabeticIsogram(null)).isTrue();
        assertThat(Isogram.isAlphabeticIsogram("")).isTrue();
        assertThat(Isogram.isFullIsogram("Hello")).isFalse();
        assertThat(Isogram.isFullIsogram("")).isTrue();
    }

    @Test
    void booleanArrayVariantRejectsNonLetters() {
        assertThatIllegalArgumentException().isThrownBy(() -> Isogram.isAlphabeticIsogram("one-two"));
    }
}
