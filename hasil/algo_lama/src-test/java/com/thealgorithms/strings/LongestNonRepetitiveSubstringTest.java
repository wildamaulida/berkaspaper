package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class LongestNonRepetitiveSubstringTest {
    @Test
    void measuresLongestUniqueCharacterWindowForBoundaryLengths() {
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("")).isZero();
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("a")).isEqualTo(1);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("ab")).isEqualTo(2);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("abcabcbb")).isEqualTo(3);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("abba")).isEqualTo(2);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("😀😀")).isEqualTo(2);
    }

    @Test
    void nullUsesNaturalNullPointerException() {
        assertThatThrownBy(() -> LongestNonRepetitiveSubstring.lengthOfLongestSubstring(null))
            .isInstanceOf(NullPointerException.class);
    }
}
