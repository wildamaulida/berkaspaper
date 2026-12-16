package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ManacherTest {

    @Test
    void returnsLongestOddOrEvenPalindrome() {
        assertThat(Manacher.longestPalindrome("cbbd")).isEqualTo("bb");
        assertThat(Manacher.longestPalindrome("aba")).isEqualTo("aba");
        assertThat(Manacher.longestPalindrome("")).isEmpty();
    }

    @Test
    void returnsSingleCharacterWhenNoLongerPalindromeExists() {
        assertThat(Manacher.longestPalindrome("abcd")).isEqualTo("a");
    }
}
