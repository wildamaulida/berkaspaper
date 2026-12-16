package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ValidParenthesesTest {
    @Test
    void acceptsCorrectlyNestedParentheses() {
        assertThat(ValidParentheses.isValid("()")).isTrue();
        assertThat(ValidParentheses.isValid("()[]{}")).isTrue();
        assertThat(ValidParentheses.isValid("{[()]}")).isTrue();
        assertThat(ValidParentheses.isValid("")).isTrue();
    }

    @Test
    void rejectsMismatchedUnmatchedAndInvalidInput() {
        assertThat(ValidParentheses.isValid("(]")).isFalse();
        assertThat(ValidParentheses.isValid("([)]")).isFalse();
        assertThat(ValidParentheses.isValid("(((")).isFalse();
        assertThat(ValidParentheses.isValid(null)).isFalse();
    }
}
