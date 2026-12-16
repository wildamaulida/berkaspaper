package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class StackPostfixNotationTest {
    @Test
    void evaluatesWhitespaceSeparatedPostfixWithCorrectOperandOrder() {
        assertThat(StackPostfixNotation.postfixEvaluate("5 6 + 2 *")).isEqualTo(22);
        assertThat(StackPostfixNotation.postfixEvaluate("9 4 -")).isEqualTo(5);
        assertThat(StackPostfixNotation.postfixEvaluate("8 2 /")).isEqualTo(4);
    }

    @Test
    void rejectsMalformedExpressionsAndUnknownOperations() {
        assertThatIllegalArgumentException().isThrownBy(() -> StackPostfixNotation.postfixEvaluate("1 +"));
        assertThatIllegalArgumentException().isThrownBy(() -> StackPostfixNotation.postfixEvaluate("1 2"));
        assertThatIllegalArgumentException().isThrownBy(() -> StackPostfixNotation.postfixEvaluate("1 2 %"));
    }
}
