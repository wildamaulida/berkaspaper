package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ParenthesesGeneratorTest {
    @Test
    void generatesExactValidParenthesesSets() {
        assertThat(ParenthesesGenerator.generateParentheses(0)).containsExactly("");
        assertThat(ParenthesesGenerator.generateParentheses(1)).containsExactly("()");
        assertThat(ParenthesesGenerator.generateParentheses(3))
            .containsExactly("((()))", "(()())", "(())()", "()(())", "()()()");
    }

    @Test
    void rejectsNegativePairCount() {
        assertThatThrownBy(() -> ParenthesesGenerator.generateParentheses(-1)).isInstanceOf(IllegalArgumentException.class);
    }
}
