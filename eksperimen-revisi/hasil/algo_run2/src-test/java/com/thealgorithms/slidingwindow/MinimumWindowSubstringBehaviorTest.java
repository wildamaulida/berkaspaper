package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinimumWindowSubstringBehaviorTest {

    @Test
    void returnsTheShortestSubstringContainingAllRequiredCharacters() {
        assertThat(MinimumWindowSubstring.minWindow("ADOBECODEBANC", "ABC")).isEqualTo("BANC");
        assertThat(MinimumWindowSubstring.minWindow("AAABBC", "AABC")).isEqualTo("AABBC");
        assertThat(MinimumWindowSubstring.minWindow("abxxab", "ab")).isEqualTo("ab");
    }

    @Test
    void handlesMissingCharactersShortInputsAndEmptySource() {
        assertThat(MinimumWindowSubstring.minWindow("a", "aa")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("abc", "z")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("", "a")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("", "")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("abc", "abc")).isEqualTo("abc");
    }

    @Test
    @Tag("suspected-bug")
    void returnsAnEmptyWindowWhenNoCharactersAreRequired() {
        assertThat(MinimumWindowSubstring.minWindow("abc", "")).isEmpty();
    }
}
