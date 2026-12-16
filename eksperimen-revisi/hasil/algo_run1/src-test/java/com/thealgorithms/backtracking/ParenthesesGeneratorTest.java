package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class ParenthesesGeneratorTest {
    @Test
    void generatesOnlyBalancedWellNestedSequences() {
        assertThat(ParenthesesGenerator.generateParentheses(3))
            .containsExactly("((()))", "(()())", "(())()", "()(())", "()()()");
    }

    @Test
    void handlesZeroPairsAndRejectsNegativePairCount() {
        assertThat(ParenthesesGenerator.generateParentheses(0)).containsExactly("");
        assertThatIllegalArgumentException().isThrownBy(() -> ParenthesesGenerator.generateParentheses(-1));
    }
}
