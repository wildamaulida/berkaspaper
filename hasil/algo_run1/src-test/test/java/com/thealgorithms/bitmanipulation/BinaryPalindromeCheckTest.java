package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BinaryPalindromeCheckTest {
    @Test
    void checksBinaryPalindromesAndNonPalindromes() {
        assertThat(BinaryPalindromeCheck.isBinaryPalindrome(9)).isTrue();
        assertThat(BinaryPalindromeCheck.isBinaryPalindrome(10)).isFalse();
        assertThat(BinaryPalindromeCheck.isBinaryPalindrome(0)).isTrue();
        assertThat(BinaryPalindromeCheck.isBinaryPalindrome(-1)).isFalse();
    }
}
