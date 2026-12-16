package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestSubstringWithoutRepeatingCharactersTest {
    @Test
    void returnsTheLongestSubstringLengthWithoutRepeatedCharacters() {
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abcabcbb")).isEqualTo(3);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("pwwkew")).isEqualTo(3);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("bbbbb")).isEqualTo(1);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("")).isZero();
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("a")).isEqualTo(1);
    }
}
