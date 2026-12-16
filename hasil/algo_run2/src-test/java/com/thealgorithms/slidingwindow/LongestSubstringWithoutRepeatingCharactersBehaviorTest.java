package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LongestSubstringWithoutRepeatingCharactersBehaviorTest {

    @Test
    void returnsTheLongestSubstringLengthAcrossRepeatedPatterns() {
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abcabcbb")).isEqualTo(3);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("bbbbb")).isEqualTo(1);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("pwwkew")).isEqualTo(3);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abba")).isEqualTo(2);
    }

    @Test
    void handlesEmptySingletonAndAllUniqueStrings() {
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("")).isZero();
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("x")).isEqualTo(1);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abcdef")).isEqualTo(6);
    }
}
