package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ReverseWordsInStringTest {
    @Test
    void reversesWordsAndNormalizesWhitespace() {
        assertThat(ReverseWordsInString.reverseWordsInString("the sky is blue")).isEqualTo("blue is sky the");
        assertThat(ReverseWordsInString.reverseWordsInString("  hello   world  ")).isEqualTo("world hello");
        assertThat(ReverseWordsInString.reverseWordsInString("one")).isEqualTo("one");
        assertThat(ReverseWordsInString.reverseWordsInString("")).isEmpty();
        assertThat(ReverseWordsInString.reverseWordsInString("   ")).isEmpty();
        assertThat(ReverseWordsInString.reverseWordsInString("😀 a")).isEqualTo("a 😀");
    }

    @Test
    void nullThrowsNaturalNullPointerException() {
        assertThatThrownBy(() -> ReverseWordsInString.reverseWordsInString(null))
            .isInstanceOf(NullPointerException.class);
    }
}
