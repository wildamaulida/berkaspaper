package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class PrefixToInfixTest {
    @Test
    void recognizesOperatorsAndConvertsNestedPrefixExpression() {
        assertThat(PrefixToInfix.isOperator('-')).isTrue();
        assertThat(PrefixToInfix.isOperator('x')).isFalse();
        assertThat(PrefixToInfix.getPrefixToInfix("*+AB-CD")).isEqualTo("((A+B)*(C-D))");
        assertThat(PrefixToInfix.getPrefixToInfix("x")).isEqualTo("x");
        assertThat(PrefixToInfix.getPrefixToInfix("")).isEmpty();
    }

    @Test
    void rejectsNullAndMalformedPrefixExpressions() {
        assertThatNullPointerException().isThrownBy(() -> PrefixToInfix.getPrefixToInfix(null));
        assertThatExceptionOfType(ArithmeticException.class).isThrownBy(() -> PrefixToInfix.getPrefixToInfix("ab"));
        assertThatExceptionOfType(EmptyStackException.class).isThrownBy(() -> PrefixToInfix.getPrefixToInfix("+a"));
    }
}
