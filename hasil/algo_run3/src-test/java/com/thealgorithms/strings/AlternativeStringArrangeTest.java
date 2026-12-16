package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AlternativeStringArrangeTest {

    @Test
    void interleavesAndAppendsTheLongerRemainder() {
        assertThat(AlternativeStringArrange.arrange("abc", "XYZ")).isEqualTo("aXbYcZ");
        assertThat(AlternativeStringArrange.arrange("abcd", "12")).isEqualTo("a1b2cd");
        assertThat(AlternativeStringArrange.arrange("", "xy")).isEqualTo("xy");
    }

    @Test
    void rejectsNullInputs() {
        assertThatThrownBy(() -> AlternativeStringArrange.arrange(null, "x")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AlternativeStringArrange.arrange("x", null)).isInstanceOf(IllegalArgumentException.class);
    }
}
