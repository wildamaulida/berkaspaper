package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestCommonPrefixTest {
    @Test
    void findsSharedPrefixAndNoCommonPrefix() {
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"flower", "flow", "flight"})).isEqualTo("fl");
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"dog", "racecar"})).isEmpty();
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"single"})).isEqualTo("single");
    }

    @Test
    void returnsEmptyForNullOrEmptyArray() {
        assertThat(LongestCommonPrefix.longestCommonPrefix(null)).isEmpty();
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[0])).isEmpty();
    }
}
