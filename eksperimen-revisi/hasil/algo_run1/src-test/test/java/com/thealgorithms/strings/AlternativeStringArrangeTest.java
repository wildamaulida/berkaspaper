package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class AlternativeStringArrangeTest {
    @Test
    void alternatesAndAppendsTheLongerRemainder() {
        assertThat(AlternativeStringArrange.arrange("abc", "12345")).isEqualTo("a1b2c345");
        assertThat(AlternativeStringArrange.arrange("abcd", "12")).isEqualTo("a1b2cd");
        assertThat(AlternativeStringArrange.arrange("", "xy")).isEqualTo("xy");
        assertThat(AlternativeStringArrange.arrange("", "")).isEmpty();
    }

    @Test
    void rejectsNullInputs() {
        assertThatIllegalArgumentException().isThrownBy(() -> AlternativeStringArrange.arrange(null, "x"));
        assertThatIllegalArgumentException().isThrownBy(() -> AlternativeStringArrange.arrange("x", null));
    }
}
