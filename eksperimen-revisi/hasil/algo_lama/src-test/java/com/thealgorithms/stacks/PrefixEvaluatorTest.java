package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class PrefixEvaluatorTest {
    @Test
    void evaluatesOperatorsWithCorrectOperandOrder() {
        assertThat(PrefixEvaluator.evaluatePrefix("+ * 2 3 4")).isEqualTo(10);
        assertThat(PrefixEvaluator.evaluatePrefix("- 9 4")).isEqualTo(5);
        assertThat(PrefixEvaluator.evaluatePrefix("/ 20 3")).isEqualTo(6);
        assertThat(PrefixEvaluator.evaluatePrefix("-7")).isEqualTo(-7);
    }

    @Test
    void rejectsMalformedExpressionsAndDivisionByZero() {
        assertThatIllegalArgumentException().isThrownBy(() -> PrefixEvaluator.evaluatePrefix("1 2"))
            .withMessage("Invalid expression");
        assertThatThrownBy(() -> PrefixEvaluator.evaluatePrefix("+ 1")).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(() -> PrefixEvaluator.evaluatePrefix("/ 1 0")).isInstanceOf(ArithmeticException.class)
            .hasMessage("/ by zero");
        assertThatThrownBy(() -> PrefixEvaluator.evaluatePrefix("x")).isInstanceOf(NumberFormatException.class);
    }
}
