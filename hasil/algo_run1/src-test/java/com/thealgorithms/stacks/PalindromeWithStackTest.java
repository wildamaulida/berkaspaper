package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PalindromeWithStackTest {
    @Test
    void comparesStringsWithoutCaseSensitivityAndCanBeReused() {
        PalindromeWithStack checker = new PalindromeWithStack();
        assertThat(checker.checkPalindrome("RaceCar")).isTrue();
        assertThat(checker.checkPalindrome("algorithm")).isFalse();
        assertThat(checker.checkPalindrome("")).isTrue();
    }
}
