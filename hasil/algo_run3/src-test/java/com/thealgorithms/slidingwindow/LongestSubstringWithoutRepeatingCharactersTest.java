package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestSubstringWithoutRepeatingCharactersTest {

    @Test
    void findsLongestSubstringAcrossRepeatedCharacters() {
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abcabcbb")).isEqualTo(3);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("pwwkew")).isEqualTo(3);
    }

    @Test
    void handlesEmptySingleAndAllDistinctStrings() {
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("")).isZero();
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("x")).isEqualTo(1);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abcdef")).isEqualTo(6);
    }

    @Test
    void handlesRepeatedAndMixedCharacterBoundaries() {
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("bbbbb")).isEqualTo(1);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abba")).isEqualTo(2);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("a1!a")).isEqualTo(3);
    }
}
