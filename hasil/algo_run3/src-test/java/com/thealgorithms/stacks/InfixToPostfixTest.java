package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class InfixToPostfixTest {
    @Test
    void convertsExpressionsUsingPrecedenceAndParentheses() {
        assertThat(InfixToPostfix.infix2PostFix("a+b*c")).isEqualTo("abc*+");
        assertThat(InfixToPostfix.infix2PostFix("(a+b)*c")).isEqualTo("ab+c*");
        assertThat(InfixToPostfix.infix2PostFix("a^b")).isEqualTo("ab^");
        assertThat(InfixToPostfix.infix2PostFix("")).isEmpty();
    }

    @Test
    void rejectsUnbalancedBrackets() {
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPostfix.infix2PostFix("(a+b"));
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPostfix.infix2PostFix("a+b)"));
    }
}
