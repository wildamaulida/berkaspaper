package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ReverseWordsInStringTest {

    @Test
    void reversesWordOrderAndNormalizesWhitespace() {
        assertThat(ReverseWordsInString.reverseWordsInString("  one\t two   three  ")).isEqualTo("three two one");
        assertThat(ReverseWordsInString.reverseWordsInString("")).isEmpty();
    }
}
