package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class PalindromeTest {
    @ParameterizedTest
    @NullAndEmptySource
    void allImplementationsConsiderNullAndEmptyPalindromes(String input) {
        assertThat(Palindrome.isPalindrome(input)).isTrue();
        assertThat(Palindrome.isPalindromeRecursion(input)).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer(input)).isTrue();
    }

    @Test
    void allImplementationsAgreeForOddEvenAndLengthBoundaryInputs() {
        String[] cases = {"a", "aa", "ab", "aba", "abba", "abc", "été"};
        boolean[] expected = {true, true, false, true, true, false, true};
        for (int i = 0; i < cases.length; i++) {
            assertThat(Palindrome.isPalindrome(cases[i])).isEqualTo(expected[i]);
            assertThat(Palindrome.isPalindromeRecursion(cases[i])).isEqualTo(expected[i]);
            assertThat(Palindrome.isPalindromeTwoPointer(cases[i])).isEqualTo(expected[i]);
        }
    }

    @Test
    @Tag("suspected-bug")
    void everyImplementationShouldTreatSingleSupplementaryCharacterAsPalindrome() {
        assertThat(Palindrome.isPalindrome("😀")).isTrue();
        assertThat(Palindrome.isPalindromeRecursion("😀")).isTrue();
        assertThat(Palindrome.isPalindromeTwoPointer("😀")).isTrue();
    }
}
