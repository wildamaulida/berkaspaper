package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MinimumWindowSubstringTest {
    @Test
    void findsMinimumRequiredWindowIncludingRepeatedCharacters() {
        assertThat(MinimumWindowSubstring.minWindow("ADOBECODEBANC", "ABC")).isEqualTo("BANC");
        assertThat(MinimumWindowSubstring.minWindow("aa", "aa")).isEqualTo("aa");
        assertThat(MinimumWindowSubstring.minWindow("abc", "d")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("", "a")).isEmpty();
        assertThat(MinimumWindowSubstring.minWindow("a", "a")).isEqualTo("a");
    }

    @Test
    void seededStringsMatchBruteForceReference() {
        java.util.Random random = new java.util.Random(42);
        String alphabet = "aabc";
        for (int trial = 0; trial < 100; trial++) {
            String source = randomString(random, alphabet, random.nextInt(11));
            String required = randomString(random, alphabet, 1 + random.nextInt(4));
            assertThat(MinimumWindowSubstring.minWindow(source, required)).isEqualTo(bruteForce(source, required));
        }
    }

    @Test
    @Tag("suspected-bug")
    void emptyTargetShouldReturnEmptyWindow() {
        assertThat(MinimumWindowSubstring.minWindow("abc", "")).isEmpty();
    }

    @Test
    void nullArgumentsThrowExactNullPointerException() {
        assertThatThrownBy(() -> MinimumWindowSubstring.minWindow(null, "")).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MinimumWindowSubstring.minWindow("", null)).isInstanceOf(NullPointerException.class);
    }

    private static String randomString(java.util.Random random, String alphabet, int size) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < size; i++) {
            result.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }
        return result.toString();
    }

    private static String bruteForce(String source, String required) {
        if (required.isEmpty()) {
            return "";
        }
        Map<Character, Integer> need = new HashMap<>();
        for (char character : required.toCharArray()) {
            need.merge(character, 1, Integer::sum);
        }
        String result = "";
        for (int start = 0; start < source.length(); start++) {
            Map<Character, Integer> found = new HashMap<>();
            for (int end = start; end < source.length(); end++) {
                found.merge(source.charAt(end), 1, Integer::sum);
                if (need.entrySet().stream().allMatch(entry -> found.getOrDefault(entry.getKey(), 0) >= entry.getValue())) {
                    String candidate = source.substring(start, end + 1);
                    if (result.isEmpty() || candidate.length() < result.length()) {
                        result = candidate;
                    }
                    break;
                }
            }
        }
        return result;
    }
}
