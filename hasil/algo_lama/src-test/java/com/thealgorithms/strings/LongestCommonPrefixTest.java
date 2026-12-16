package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestCommonPrefixTest {
    @Test
    void returnsPrefixAcrossArraySizesAndMutatesArrayBySorting() {
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"flower", "flow", "flight"})).isEqualTo("fl");
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"solo"})).isEqualTo("solo");
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"ab", "cd"})).isEmpty();
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"", "a"})).isEmpty();
        String[] sortedInPlace = {"z", "a"};
        LongestCommonPrefix.longestCommonPrefix(sortedInPlace);
        assertThat(sortedInPlace).containsExactly("a", "z");
    }

    @Test
    void handlesNullAndEmptyArraysAndSurrogatePrefixes() {
        assertThat(LongestCommonPrefix.longestCommonPrefix(null)).isEmpty();
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[0])).isEmpty();
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"😀a", "😀b"})).isEqualTo("😀");
    }
}
