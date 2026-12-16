package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PalindromeTest {
    @Test
    void allImplementationsAgreeForPalindromesAndNonPalindromes() {
        assertThat(Palindrome.isPalindrome("level")).isTrue();
        assertThat(Palindrome.isPalindromeRecursion("level")).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer("level")).isTrue();
        assertThat(Palindrome.isPalindrome("lever")).isFalse();
        assertThat(Palindrome.isPalindromeRecursion("lever")).isFalse();
        assertThat(Palindrome.isPalindromeTwoPointer("lever")).isFalse();
    }

    @Test
    void nullAndShortInputsArePalindromes() {
        assertThat(Palindrome.isPalindrome(null)).isTrue();
        assertThat(Palindrome.isPalindromeRecursion(null)).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer(null)).isTrue();
        assertThat(Palindrome.isPalindrome("")).isTrue();
        assertThat(Palindrome.isPalindromeRecursion("x")).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer("x")).isTrue();
    }
}
