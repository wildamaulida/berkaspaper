package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestCommonSubstringTest {

    @Test
    void returnsLongestContiguousMatch() {
        assertThat(LongestCommonSubstring.longestCommonSubstring("xabcdz", "yyabcq")).isEqualTo("abc");
        assertThat(LongestCommonSubstring.longestCommonSubstring("abc", "XYZ")).isEmpty();
    }

    @Test
    void handlesNullAndEmptyInput() {
        assertThat(LongestCommonSubstring.longestCommonSubstring(null, "abc")).isEmpty();
        assertThat(LongestCommonSubstring.longestCommonSubstring("abc", "")).isEmpty();
    }
}
