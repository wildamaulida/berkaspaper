package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class PostfixEvaluatorTest {
    @Test
    void evaluatesEachOperatorAndPreservesOperandOrder() {
        assertThat(PostfixEvaluator.evaluatePostfix("5 6 + 2 *")).isEqualTo(22);
        assertThat(PostfixEvaluator.evaluatePostfix("9 4 -")).isEqualTo(5);
        assertThat(PostfixEvaluator.evaluatePostfix("20 3 /")).isEqualTo(6);
        assertThat(PostfixEvaluator.evaluatePostfix("-7")).isEqualTo(-7);
    }

    @Test
    void rejectsLeftoverOperandsAndReportsMalformedOrArithmeticInputs() {
        assertThatIllegalArgumentException().isThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 2"))
            .withMessage("Invalid expression");
        assertThatThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 +")).isInstanceOf(EmptyStackException.class);
        assertThatThrownBy(() -> PostfixEvaluator.evaluatePostfix("1 0 /")).isInstanceOf(ArithmeticException.class)
            .hasMessage("/ by zero");
        assertThatThrownBy(() -> PostfixEvaluator.evaluatePostfix("x")).isInstanceOf(NumberFormatException.class);
    }
}
