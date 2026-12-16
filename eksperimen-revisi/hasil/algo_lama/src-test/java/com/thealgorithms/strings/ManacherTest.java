package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class ManacherTest {
    @ParameterizedTest
    @NullAndEmptySource
    void emptyStringHasEmptyLongestPalindromeAndNullFails(String input) {
        if (input == null) {
            assertThatThrownBy(() -> Manacher.longestPalindrome(input)).isInstanceOf(NullPointerException.class);
        } else {
            assertThat(Manacher.longestPalindrome(input)).isEmpty();
        }
    }

    @Test
    void handlesLengthOneTwoOddEvenAndUnicodePalindromes() {
        assertThat(Manacher.longestPalindrome("x")).isEqualTo("x");
        assertThat(Manacher.longestPalindrome("ab")).isEqualTo("a");
        assertThat(Manacher.longestPalindrome("babad")).isIn("bab", "aba");
        assertThat(Manacher.longestPalindrome("cbbd")).isEqualTo("bb");
        assertThat(Manacher.longestPalindrome("été")).isEqualTo("été");
        assertThat(Manacher.longestPalindrome("abc")).hasSize(1);
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void shouldPreserveSupplementaryCharactersInPalindromeSearch() {
        assertThat(Manacher.longestPalindrome("😀")).isEqualTo("😀");
    }
}
