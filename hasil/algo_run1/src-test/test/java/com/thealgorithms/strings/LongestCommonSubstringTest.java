package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestCommonSubstringTest {
    @Test
    void findsLongestContiguousMatchAndNoMatch() {
        assertThat(LongestCommonSubstring.longestCommonSubstring("abcdef", "zcdemf")).isEqualTo("cde");
        assertThat(LongestCommonSubstring.longestCommonSubstring("abc", "xyz")).isEmpty();
    }

    @Test
    void handlesNullAndEmptyInputs() {
        assertThat(LongestCommonSubstring.longestCommonSubstring(null, "a")).isEmpty();
        assertThat(LongestCommonSubstring.longestCommonSubstring("a", null)).isEmpty();
        assertThat(LongestCommonSubstring.longestCommonSubstring("", "a")).isEmpty();
    }
}
