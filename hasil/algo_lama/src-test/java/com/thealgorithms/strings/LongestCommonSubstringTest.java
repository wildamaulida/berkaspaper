package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.api.Test;

class LongestCommonSubstringTest {
    @ParameterizedTest
    @NullAndEmptySource
    void nullOrEmptyFirstStringHasNoCommonSubstring(String input) {
        assertThat(LongestCommonSubstring.longestCommonSubstring(input, "abc")).isEmpty();
    }

    @Test
    void findsLongestContiguousMatchIncludingLengthOneAndSurrogateUnits() {
        assertThat(LongestCommonSubstring.longestCommonSubstring("abcdef", "zcdemf")).isEqualTo("cde");
        assertThat(LongestCommonSubstring.longestCommonSubstring("x", "x")).isEqualTo("x");
        assertThat(LongestCommonSubstring.longestCommonSubstring("ab", "cd")).isEmpty();
        assertThat(LongestCommonSubstring.longestCommonSubstring("ab", "b")).isEqualTo("b");
        assertThat(LongestCommonSubstring.longestCommonSubstring("😀a", "x😀b")).isEqualTo("😀");
        assertThat(LongestCommonSubstring.longestCommonSubstring("abc", null)).isEmpty();
    }
}
