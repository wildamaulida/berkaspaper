package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PrefixEvaluatorTest {
    @Test
    void evaluatesArithmeticWithOperandOrderPreserved() {
        assertThat(PrefixEvaluator.evaluatePrefix("+ * 2 3 4")).isEqualTo(10);
        assertThat(PrefixEvaluator.evaluatePrefix("- 9 4")).isEqualTo(5);
        assertThat(PrefixEvaluator.evaluatePrefix("/ -8 2")).isEqualTo(-4);
    }

    @Test
    void rejectsExpressionsWithExtraOperandsAndZeroDivisorsRaiseArithmeticException() {
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> PrefixEvaluator.evaluatePrefix("+ 1 2 3"));
        assertThatExceptionOfType(ArithmeticException.class)
            .isThrownBy(() -> PrefixEvaluator.evaluatePrefix("/ 1 0"));
    }

    @Test
    @Tag("suspected-bug")
    void malformedExpressionWithTooFewOperandsUsesDocumentedException() {
        assertThatExceptionOfType(IllegalArgumentException.class)
            .isThrownBy(() -> PrefixEvaluator.evaluatePrefix("+ 1"));
    }
}
