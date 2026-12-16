package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class PostfixToInfixTest {
    @Test
    void convertsPostfixAndRecognizesOperatorsIncludingExponentiation() {
        assertThat(PostfixToInfix.getPostfixToInfix("abc*+")).isEqualTo("(a+(b*c))");
        assertThat(PostfixToInfix.getPostfixToInfix("ab^")).isEqualTo("(a^b)");
        assertThat(PostfixToInfix.getPostfixToInfix("x")).isEqualTo("x");
        assertThat(PostfixToInfix.getPostfixToInfix("")).isEmpty();
        assertThat(PostfixToInfix.isOperator('^')).isTrue();
        assertThat(PostfixToInfix.isOperator('x')).isFalse();
    }

    @Test
    void rejectsMalformedInputAndNull() {
        assertThatIllegalArgumentException().isThrownBy(() -> PostfixToInfix.getPostfixToInfix("ab"))
            .withMessage("Invalid Postfix Expression");
        assertThatIllegalArgumentException().isThrownBy(() -> PostfixToInfix.getPostfixToInfix("+ab"))
            .withMessage("Invalid Postfix Expression");
        assertThatThrownBy(() -> PostfixToInfix.getPostfixToInfix(null)).isInstanceOf(NullPointerException.class);
    }
}
