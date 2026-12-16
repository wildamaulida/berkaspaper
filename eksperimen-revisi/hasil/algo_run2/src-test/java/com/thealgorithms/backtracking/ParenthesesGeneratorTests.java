package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class ParenthesesGeneratorTests {
    @Test
    void generatesEveryBalancedCombinationInBacktrackingOrder() {
        assertThat(ParenthesesGenerator.generateParentheses(3))
            .containsExactly("((()))", "(()())", "(())()", "()(())", "()()()");
    }

    @Test
    void handlesZeroPairsAndRejectsNegativePairs() {
        assertThat(ParenthesesGenerator.generateParentheses(0)).containsExactly("");
        assertThrows(IllegalArgumentException.class, () -> ParenthesesGenerator.generateParentheses(-1));
    }
}
