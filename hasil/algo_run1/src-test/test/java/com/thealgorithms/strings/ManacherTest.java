package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ManacherTest {
    @Test
    void findsOddAndEvenPalindromesAndHandlesBoundaries() {
        assertThat(Manacher.longestPalindrome("babad")).isEqualTo("bab");
        assertThat(Manacher.longestPalindrome("cbbd")).isEqualTo("bb");
        assertThat(Manacher.longestPalindrome("a")).isEqualTo("a");
        assertThat(Manacher.longestPalindrome("")).isEmpty();
    }
}
