package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestRepeatedSubstringTest {
    @Test
    void returnsLongestRepeatedSubstringOrEmpty() {
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("banana")).isEqualTo("ana");
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("abcd")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("a")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring(null)).isEmpty();
    }

    @Test
    void buildsAdjacentSuffixLcpValues() {
        assertThat(LongestRepeatedSubstring.buildLcpArray("banana", new int[] {5, 3, 1, 0, 4, 2}))
            .containsExactly(1, 3, 0, 0, 2);
    }
}
