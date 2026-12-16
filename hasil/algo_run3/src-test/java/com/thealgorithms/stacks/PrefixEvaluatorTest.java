package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PrefixEvaluatorTest {
    @Test
    void evaluatesPrefixWithCorrectOperandOrder() {
        assertThat(PrefixEvaluator.evaluatePrefix("+ * 2 3 4")).isEqualTo(10);
        assertThat(PrefixEvaluator.evaluatePrefix("- 8 3")).isEqualTo(5);
        assertThat(PrefixEvaluator.evaluatePrefix("/ 7 2")).isEqualTo(3);
        assertThat(PrefixEvaluator.evaluatePrefix("* -4 3")).isEqualTo(-12);
    }

    @Test
    void rejectsExpressionsWithExtraValues() {
        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> PrefixEvaluator.evaluatePrefix("1 2"));
    }

    @Tag("suspected-bug")
    @Test
    void reportsTooFewOperandsAsInvalidExpression() {
        assertThatExceptionOfType(IllegalArgumentException.class).isThrownBy(() -> PrefixEvaluator.evaluatePrefix("+"));
    }
}
