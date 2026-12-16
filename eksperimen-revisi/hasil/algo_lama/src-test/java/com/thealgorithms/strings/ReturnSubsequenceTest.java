package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ReturnSubsequenceTest {
    @Test
    void returnsPowerSetInDocumentedRecursiveOrderForZeroOneAndTwoCharacters() {
        assertThat(ReturnSubsequence.getSubsequences("")).containsExactly("");
        assertThat(ReturnSubsequence.getSubsequences("a")).containsExactly("", "a");
        assertThat(ReturnSubsequence.getSubsequences("ab")).containsExactly("", "b", "a", "ab");
        assertThat(ReturnSubsequence.getSubsequences("😀")).containsExactly("", "\ude00", "\ud83d", "😀");
        assertThat(ReturnSubsequence.getSubsequences("😀a")).hasSize(8);
    }

    @Test
    void nullThrowsNaturalNullPointerException() {
        assertThatThrownBy(() -> ReturnSubsequence.getSubsequences(null)).isInstanceOf(NullPointerException.class);
    }
}
