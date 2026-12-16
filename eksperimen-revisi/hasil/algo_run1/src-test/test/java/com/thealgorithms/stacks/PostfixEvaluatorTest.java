package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PostfixEvaluatorTest {
    @Test
    void evaluatesArithmeticWithOperandOrderPreserved() {
        assertThat(PostfixEvaluator.evaluatePostfix("5 6 + 2 *")).isEqualTo(22);
        assertThat(PostfixEvaluator.evaluatePostfix("9 4 - 2 /")).isEqualTo(2);
        assertThat(PostfixEvaluator.evaluatePostfix("-3 2 *")).isEqualTo(-6);
    }

    @Test
    void rejectsExpressionsWithExtraOperandsAndZeroDivisorsRaiseArithmeticException() {
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 2"));
        assertThatExceptionOfType(ArithmeticException.class)
            .isThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 0 /"));
    }

    @Test
    @Tag("suspected-bug")
    void malformedExpressionWithTooFewOperandsUsesDocumentedException() {
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> PostfixEvaluator.evaluatePostfix("5 +"));
    }
}
