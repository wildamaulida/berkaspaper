package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class InfixToPostfixTest {
    @Test
    void convertsOperatorsByPrecedenceAndParentheses() {
        assertThat(InfixToPostfix.infix2PostFix("a+b*c")).isEqualTo("abc*+");
        assertThat(InfixToPostfix.infix2PostFix("(a+b)*c")).isEqualTo("ab+c*");
        assertThat(InfixToPostfix.infix2PostFix("A1/(b-2)")).isEqualTo("A1b2-/");
    }

    @Test
    void rejectsUnbalancedParentheses() {
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPostfix.infix2PostFix("(a+b"));
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPostfix.infix2PostFix("a+b)"));
    }
}
