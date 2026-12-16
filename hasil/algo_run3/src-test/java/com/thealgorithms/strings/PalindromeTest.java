package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PalindromeTest {

    @Test
    void allImplementationsAgreeForPalindromeAndNonPalindrome() {
        assertThat(Palindrome.isPalindrome("racecar")).isTrue();
        assertThat(Palindrome.isPalindromeRecursion("racecar")).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer("racecar")).isTrue();
        assertThat(Palindrome.isPalindrome("hello")).isFalse();
        assertThat(Palindrome.isPalindromeRecursion("hello")).isFalse();
        assertThat(Palindrome.isPalindromeTwoPointer("hello")).isFalse();
    }

    @Test
    void considersNullAndEmptyStringsPalindromes() {
        assertThat(Palindrome.isPalindrome(null)).isTrue();
        assertThat(Palindrome.isPalindromeRecursion("")).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer(null)).isTrue();
    }
}
