package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ReverseWordsInStringTest {
    @Test
    void reversesWordOrderAndNormalizesWhitespace() {
        assertThat(ReverseWordsInString.reverseWordsInString("  the   sky is blue  ")).isEqualTo("blue is sky the");
        assertThat(ReverseWordsInString.reverseWordsInString("single")).isEqualTo("single");
        assertThat(ReverseWordsInString.reverseWordsInString("")).isEmpty();
    }
}
