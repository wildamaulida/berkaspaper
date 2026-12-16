package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class IsogramTest {

    @Test
    void distinguishesAlphabeticAndFullIsograms() {
        assertThat(Isogram.isAlphabeticIsogram("Dermatoglyphics")).isTrue();
        assertThat(Isogram.isAlphabeticIsogram("letter")).isFalse();
        assertThat(Isogram.isFullIsogram("a-b")).isTrue();
        assertThat(Isogram.isFullIsogram("a-a")).isFalse();
    }

    @Test
    void handlesEmptyInputAndRejectsNonlettersInAlphabeticMode() {
        assertThat(Isogram.isAlphabeticIsogram(null)).isTrue();
        assertThat(Isogram.isAlphabeticIsogram("")).isTrue();
        assertThatThrownBy(() -> Isogram.isAlphabeticIsogram("cat!")).isInstanceOf(IllegalArgumentException.class);
    }
}
