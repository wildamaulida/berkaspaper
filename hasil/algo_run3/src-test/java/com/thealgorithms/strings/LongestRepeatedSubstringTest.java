package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestRepeatedSubstringTest {

    @Test
    void returnsLongestRepeatedSubstringOrEmptyWhenNoneExists() {
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("banana")).isEqualTo("ana");
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("abcd")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("aaaa")).isEqualTo("aaa");
    }

    @Test
    void handlesNullAndShortStrings() {
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring(null)).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("a")).isEmpty();
    }
}
