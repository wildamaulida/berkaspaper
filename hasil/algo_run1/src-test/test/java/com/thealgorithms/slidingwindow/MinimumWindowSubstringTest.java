package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinimumWindowSubstringTest {
    @Test
    void findsTheShortestSubstringContainingRequiredCharacters() {
        assertThat(MinimumWindowSubstring.minWindow("ADOBECODEBANC", "ABC")).isEqualTo("BANC");
        assertThat(MinimumWindowSubstring.minWindow("aaab", "aab")).isEqualTo("aab");
        assertThat(MinimumWindowSubstring.minWindow("a", "aa")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("abcdef", "xyz")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("", "a")).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void treatsAnEmptyRequirementAsAnEmptyWindow() {
        assertThat(MinimumWindowSubstring.minWindow("abc", "")).isEmpty();
    }
}
