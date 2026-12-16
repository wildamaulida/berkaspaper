package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class PrefixToInfixTest {
    @Test
    void convertsPrefixAndHandlesSingleOrEmptyExpression() {
        assertThat(PrefixToInfix.getPrefixToInfix("*+ab-cd")).isEqualTo("((a+b)*(c-d))");
        assertThat(PrefixToInfix.getPrefixToInfix("x")).isEqualTo("x");
        assertThat(PrefixToInfix.getPrefixToInfix("")).isEmpty();
        assertThat(PrefixToInfix.isOperator('+')).isTrue();
        assertThat(PrefixToInfix.isOperator('x')).isFalse();
    }

    @Test
    void distinguishesNullUnderflowAndExtraOperandErrors() {
        assertThatThrownBy(() -> PrefixToInfix.getPrefixToInfix(null)).isInstanceOf(NullPointerException.class)
            .hasMessage("Null prefix expression");
        assertThatThrownBy(() -> PrefixToInfix.getPrefixToInfix("+a")).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(() -> PrefixToInfix.getPrefixToInfix("ab")).isInstanceOf(ArithmeticException.class)
            .hasMessage("Malformed prefix expression");
    }
}
