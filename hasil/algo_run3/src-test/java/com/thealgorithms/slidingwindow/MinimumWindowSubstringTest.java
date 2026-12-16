package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinimumWindowSubstringTest {

    @Test
    void findsMinimumWindowWithRepeatedRequiredCharacters() {
        assertThat(MinimumWindowSubstring.minWindow("ADOBECODEBANC", "ABC")).isEqualTo("BANC");
        assertThat(MinimumWindowSubstring.minWindow("aaflslflsldkalskaaa", "aaa")).isEqualTo("aaa");
    }

    @Test
    void returnsEmptyWhenTheTargetCannotBeCovered() {
        assertThat(MinimumWindowSubstring.minWindow("a", "aa")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("abcdef", "xyz")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("", "a")).isEmpty();
    }

    @Test
    void handlesExactAndSingleCharacterWindows() {
        assertThat(MinimumWindowSubstring.minWindow("abc", "abc")).isEqualTo("abc");
        assertThat(MinimumWindowSubstring.minWindow("ab", "b")).isEqualTo("b");
        assertThat(MinimumWindowSubstring.minWindow("baa", "a")).isEqualTo("a");
    }

    @Test
    @Tag("suspected-bug")
    void emptyTargetShouldHaveAnEmptyMinimumWindow() {
        assertThat(MinimumWindowSubstring.minWindow("a", "")).isEmpty();
    }
}
