package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class StringAlgorithmTest {

    @Test
    void boothsAlgorithmFindsMinimalRotationAndUsesEarliestEquivalentIndex() {
        assertThat(BoothsAlgorithm.minimalRotationIndex("baca")).isEqualTo(3);
        assertThat(BoothsAlgorithm.minimalRotationIndex("aaaa")).isZero();
        assertThat(BoothsAlgorithm.minimalRotationIndex("caba")).isEqualTo(1);
        assertThat(BoothsAlgorithm.minimalRotationIndex("x")).isZero();
        assertThat(BoothsAlgorithm.minimalRotationIndex("")).isZero();
        assertThatIllegalArgumentException().isThrownBy(() -> BoothsAlgorithm.minimalRotationIndex(null));
    }

    @Test
    void kasaiBuildsLcpArrayAndValidatesInputs() {
        assertThat(KasaiAlgorithm.kasai("banana", new int[] {5, 3, 1, 0, 4, 2})).containsExactly(1, 3, 0, 0, 2, 0);
        assertThat(KasaiAlgorithm.kasai("", new int[0])).isEmpty();
        assertThatIllegalArgumentException().isThrownBy(() -> KasaiAlgorithm.kasai(null, new int[0]));
        assertThatIllegalArgumentException().isThrownBy(() -> KasaiAlgorithm.kasai("abc", null));
        assertThatIllegalArgumentException().isThrownBy(() -> KasaiAlgorithm.kasai("abc", new int[] {0, 1}));
        assertThatIllegalArgumentException().isThrownBy(() -> KasaiAlgorithm.kasai("abc", new int[] {0, 1, 3}));
    }

    @Test
    void longestCommonPrefixHandlesSharedAndMissingPrefixes() {
        String[] words = {"flower", "flow", "flight"};
        assertThat(LongestCommonPrefix.longestCommonPrefix(words)).isEqualTo("fl");
        assertThat(words).containsExactly("flight", "flow", "flower");
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"dog", "racecar", "car"})).isEmpty();
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[] {"only"})).isEqualTo("only");
        assertThat(LongestCommonPrefix.longestCommonPrefix(new String[0])).isEmpty();
        assertThat(LongestCommonPrefix.longestCommonPrefix(null)).isEmpty();
    }

    @Test
    void longestCommonSubstringRequiresContiguousCharacters() {
        assertThat(LongestCommonSubstring.longestCommonSubstring("abcdef", "zcdemf")).isEqualTo("cde");
        assertThat(LongestCommonSubstring.longestCommonSubstring("abc", "xyz")).isEmpty();
        assertThat(LongestCommonSubstring.longestCommonSubstring("abc", "")).isEmpty();
        assertThat(LongestCommonSubstring.longestCommonSubstring(null, "abc")).isEmpty();
        assertThat(LongestCommonSubstring.longestCommonSubstring("abc", null)).isEmpty();
    }

    @Test
    void longestNonRepetitiveSubstringTracksTheCurrentWindow() {
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("abcabcbb")).isEqualTo(3);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("abba")).isEqualTo(2);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("pwwkew")).isEqualTo(3);
        assertThat(LongestNonRepetitiveSubstring.lengthOfLongestSubstring("")).isZero();
    }

    @Test
    void longestRepeatedSubstringHandlesRepeatedAndUniqueText() {
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("banana")).isEqualTo("ana");
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("abcd")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("a")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring("")).isEmpty();
        assertThat(LongestRepeatedSubstring.longestRepeatedSubstring(null)).isEmpty();
    }

    @Test
    void factorizesTextIntoNonIncreasingLyndonWords() {
        assertThat(LyndonFactorization.factorize("caba")).containsExactly("c", "ab", "a");
        assertThat(LyndonFactorization.factorize("aaa")).containsExactly("a", "a", "a");
        assertThat(LyndonFactorization.factorize("")).isEmpty();
        assertThatIllegalArgumentException().isThrownBy(() -> LyndonFactorization.factorize(null));
    }

    @Test
    void manacherFindsOddEvenAndEmptyPalindromes() {
        assertThat(Manacher.longestPalindrome("babad")).isEqualTo("bab");
        assertThat(Manacher.longestPalindrome("cbbd")).isEqualTo("bb");
        assertThat(Manacher.longestPalindrome("")).isEmpty();
        assertThat(Manacher.longestPalindrome("a")).isEqualTo("a");
    }

    @Test
    void parsesIntegersWithSignsStopsAndOverflowClamping() {
        assertThat(MyAtoi.myAtoi("   -42 with text")).isEqualTo(-42);
        assertThat(MyAtoi.myAtoi("+17")).isEqualTo(17);
        assertThat(MyAtoi.myAtoi("words 123")).isZero();
        assertThat(MyAtoi.myAtoi("12 34")).isEqualTo(12);
        assertThat(MyAtoi.myAtoi("")).isZero();
        assertThat(MyAtoi.myAtoi(null)).isZero();
        assertThat(MyAtoi.myAtoi("2147483648")).isEqualTo(Integer.MAX_VALUE);
        assertThat(MyAtoi.myAtoi("-2147483649")).isEqualTo(Integer.MIN_VALUE);
        assertThat(MyAtoi.myAtoi("-2147483648")).isEqualTo(Integer.MIN_VALUE);
    }

    @Test
    void buildsSuffixArraysForTypicalAndDegenerateStrings() {
        assertThat(SuffixArray.buildSuffixArray("banana")).containsExactly(5, 3, 1, 0, 4, 2);
        assertThat(SuffixArray.buildSuffixArray("aaaa")).containsExactly(3, 2, 1, 0);
        assertThat(SuffixArray.buildSuffixArray("a")).containsExactly(0);
        assertThat(SuffixArray.buildSuffixArray("")).isEmpty();
    }

}
