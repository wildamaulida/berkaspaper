package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestNonRepetitiveSubstringTest {

    @Test
    void computesLongestWindowWithoutRepeatedCharacters() {
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("abcabcbb")).isEqualTo(3);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("abba")).isEqualTo(2);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("")).isZero();
    }
}
