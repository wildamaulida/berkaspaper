package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LongestSubstringWithoutRepeatingCharactersTest {
    @Test
    void handlesEmptySingletonAndCanonicalRepeatedStrings() {
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("")).isZero();
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("x")).isEqualTo(1);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("abcabcbb")).isEqualTo(3);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("bbbbb")).isEqualTo(1);
        assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring("pwwkew")).isEqualTo(3);
    }

    @Test
    void seededStringsMatchBruteForceOracle() {
        Random random = new Random(42);
        String alphabet = "abca";
        for (int trial = 0; trial < 100; trial++) {
            StringBuilder value = new StringBuilder();
            int size = random.nextInt(16);
            for (int i = 0; i < size; i++) {
                value.append(alphabet.charAt(random.nextInt(alphabet.length())));
            }
            assertThat(LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring(value.toString()))
                .isEqualTo(bruteForce(value.toString()));
        }
    }

    @Test
    void nullInputThrowsExactNullPointerException() {
        assertThatThrownBy(() -> LongestSubstringWithoutRepeatingCharacters.lengthOfLongestSubstring(null))
            .isInstanceOf(NullPointerException.class);
    }

    private static int bruteForce(String value) {
        int longest = 0;
        for (int start = 0; start < value.length(); start++) {
            boolean[] seen = new boolean[Character.MAX_VALUE + 1];
            for (int end = start; end < value.length(); end++) {
                char character = value.charAt(end);
                if (seen[character]) {
                    break;
                }
                seen[character] = true;
                longest = Math.max(longest, end - start + 1);
            }
        }
        return longest;
    }
}
