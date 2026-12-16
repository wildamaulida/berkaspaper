package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class PostfixToInfixTest {
    @Test
    void identifiesOperatorsAndConvertsPostfixExpressions() {
        assertThat(PostfixToInfix.isOperator('+')).isTrue();
        assertThat(PostfixToInfix.isOperator('x')).isFalse();
        assertThat(PostfixToInfix.getPostfixToInfix("ab+c*")).isEqualTo("((a+b)*c)");
        assertThat(PostfixToInfix.getPostfixToInfix("")).isEmpty();
    }

    @Test
    void validatesPostfixOperandAndOperatorCounts() {
        assertThat(PostfixToInfix.isValidPostfixExpression("a")).isTrue();
        assertThat(PostfixToInfix.isValidPostfixExpression("ab+")).isTrue();
        assertThat(PostfixToInfix.isValidPostfixExpression("a+")).isFalse();
        assertThat(PostfixToInfix.isValidPostfixExpression("ab")).isFalse();
        assertThatIllegalArgumentException().isThrownBy(() -> PostfixToInfix.getPostfixToInfix("a+"));
    }
}
