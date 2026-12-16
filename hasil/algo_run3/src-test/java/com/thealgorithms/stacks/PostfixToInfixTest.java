package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class PostfixToInfixTest {
    @Test
    void recognizesOperatorsAndConvertsPostfixStructure() {
        assertThat(PostfixToInfix.isOperator('+')).isTrue();
        assertThat(PostfixToInfix.isOperator('^')).isTrue();
        assertThat(PostfixToInfix.isOperator('x')).isFalse();
        assertThat(PostfixToInfix.getPostfixToInfix("ab+c*")).isEqualTo("((a+b)*c)");
        assertThat(PostfixToInfix.getPostfixToInfix("a")).isEqualTo("a");
        assertThat(PostfixToInfix.getPostfixToInfix("")).isEmpty();
    }

    @Test
    void rejectsPostfixExpressionsWithInvalidOperandCounts() {
        assertThat(PostfixToInfix.isValidPostfixExpression("ab+")).isTrue();
        assertThat(PostfixToInfix.isValidPostfixExpression("ab")).isFalse();
        assertThatIllegalArgumentException().isThrownBy(() -> PostfixToInfix.getPostfixToInfix("ab++"));
    }
}
