package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PostfixEvaluatorTest {
    @Test
    void evaluatesOperatorsInCorrectOperandOrder() {
        assertThat(PostfixEvaluator.evaluatePostfix("5 6 + 2 *")).isEqualTo(22);
        assertThat(PostfixEvaluator.evaluatePostfix("8 3 -")).isEqualTo(5);
        assertThat(PostfixEvaluator.evaluatePostfix("7 2 /")).isEqualTo(3);
        assertThat(PostfixEvaluator.evaluatePostfix("-4 3 *")).isEqualTo(-12);
    }

    @Test
    void rejectsExpressionsWithExtraValues() {
        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> PostfixEvaluator.evaluatePostfix("2 3"));
    }

    @Tag("suspected-bug")
    @Test
    void reportsTooFewOperandsAsInvalidExpression() {
        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> PostfixEvaluator.evaluatePostfix("+"));
    }
}
