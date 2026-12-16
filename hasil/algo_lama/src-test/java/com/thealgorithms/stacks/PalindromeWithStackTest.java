package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class PalindromeWithStackTest {
    @Test
    void checksCaseInsensitivelyAndSupportsEmptySingleAndRepeatedCalls() {
        PalindromeWithStack checker = new PalindromeWithStack();
        assertThat(checker.checkPalindrome("RaceCar")).isTrue();
        assertThat(checker.checkPalindrome("abca")).isFalse();
        assertThat(checker.checkPalindrome("")).isTrue();
        assertThat(checker.checkPalindrome("x")).isTrue();
        assertThat(checker.checkPalindrome("level")).isTrue();
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThatThrownBy(() -> new PalindromeWithStack().checkPalindrome(null)).isInstanceOf(NullPointerException.class);
    }
}
