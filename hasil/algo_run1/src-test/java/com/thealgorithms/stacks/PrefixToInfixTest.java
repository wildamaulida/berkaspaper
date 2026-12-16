package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class PrefixToInfixTest {
    @Test
    void recognizesOperatorsAndConvertsNestedPrefixExpressions() {
        assertThat(PrefixToInfix.isOperator('^')).isTrue();
        assertThat(PrefixToInfix.isOperator('a')).isFalse();
        assertThat(PrefixToInfix.getPrefixToInfix("*+abc")).isEqualTo("((a+b)*c)");
        assertThat(PrefixToInfix.getPrefixToInfix("")).isEmpty();
    }

    @Test
    void rejectsNullAndMalformedExcessOperands() {
        assertThatNullPointerException().isThrownBy(() -> PrefixToInfix.getPrefixToInfix(null));
        assertThatExceptionOfType(ArithmeticException.class).isThrownBy(() -> PrefixToInfix.getPrefixToInfix("abc"));
    }
}
