package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class StackPostfixNotationTest {
    @Test
    void evaluatesScannerTokenizedPostfixInputIncludingWhitespaceAndNegatives() {
        assertThat(StackPostfixNotation.postfixEvaluate("5 6 + 2 *")).isEqualTo(22);
        assertThat(StackPostfixNotation.postfixEvaluate("  9   4 - ")).isEqualTo(5);
        assertThat(StackPostfixNotation.postfixEvaluate("-7")).isEqualTo(-7);
        assertThat(StackPostfixNotation.postfixEvaluate("20 3 /")).isEqualTo(6);
    }

    @Test
    void reportsUnknownOperationsTooFewOperandsAndTrailingValuesExactly() {
        assertThatIllegalArgumentException().isThrownBy(() -> StackPostfixNotation.postfixEvaluate("2 3 ?"))
            .withMessage("exp contains an unknown operation.");
        assertThatIllegalArgumentException().isThrownBy(() -> StackPostfixNotation.postfixEvaluate("2 +"))
            .withMessage("exp is not a proper postfix expression (too few arguments).");
        assertThatIllegalArgumentException().isThrownBy(() -> StackPostfixNotation.postfixEvaluate("2 3"))
            .withMessage("exp is not a proper postfix expression.");
    }
}
