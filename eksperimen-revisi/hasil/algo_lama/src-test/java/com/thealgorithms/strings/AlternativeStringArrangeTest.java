package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AlternativeStringArrangeTest {
    @Test
    void alternatesCharactersAndAppendsLongerRemainder() {
        assertThat(AlternativeStringArrange.arrange("abc", "12345")).isEqualTo("a1b2c345");
        assertThat(AlternativeStringArrange.arrange("abcd", "12")).isEqualTo("a1b2cd");
        assertThat(AlternativeStringArrange.arrange("", "xy")).isEqualTo("xy");
        assertThat(AlternativeStringArrange.arrange("x", "")).isEqualTo("x");
        assertThat(AlternativeStringArrange.arrange("", "")).isEmpty();
    }

    @Test
    void rejectsNullInputsWithExactMessage() {
        assertThatThrownBy(() -> AlternativeStringArrange.arrange(null, "x"))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input strings must not be null");
        assertThatThrownBy(() -> AlternativeStringArrange.arrange("x", null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input strings must not be null");
    }
}
