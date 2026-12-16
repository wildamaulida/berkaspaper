package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PalindromeTest {

    @ParameterizedTest
    @CsvSource({"'racecar', true", "'abba', true", "'abca', false", "'', true", "'x', true"})
    void shouldCheckPalindromeAcrossImplementations(String input, boolean expected) {
        assertThat(Palindrome.isPalindrome(input)).isEqualTo(expected);
        assertThat(Palindrome.isPalindromeRecursion(input)).isEqualTo(expected);
        assertThat(Palindrome.isPalindromeTwoPointer(input)).isEqualTo(expected);
    }

    @Test
    void shouldTreatNullAsPalindromeForEveryImplementation() {
        assertThat(Palindrome.isPalindrome(null)).isTrue();
        assertThat(Palindrome.isPalindromeRecursion(null)).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer(null)).isTrue();
    }
}
