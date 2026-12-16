package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestRepeatedSubstringTest {
    @Test
    void returnsLongestRepeatedSubstringOrEmptyAtShortLengths() {
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring(null)).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("x")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("banana")).isEqualTo("ana");
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("abcd")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("aaaa")).isEqualTo("aaa");
    }

    @Test
    void kasaiHelperComputesAdjacentSuffixLcpValues() {
        assertThat(LongestRepeatedSubstring.buildLcpArray("banana", new int[] {5, 3, 1, 0, 4, 2}))
            .containsExactly(1, 3, 0, 0, 2);
        assertThat(LongestRepeatedSubstring.buildLcpArray("ab", new int[] {0, 1})).containsExactly(0);
    }
}
