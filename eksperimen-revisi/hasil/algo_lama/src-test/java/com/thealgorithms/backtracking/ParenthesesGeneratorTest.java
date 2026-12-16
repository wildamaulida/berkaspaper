package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class ParenthesesGeneratorTest {
    @Test
    @Timeout(2)
    void generatesCatalanCountsOfDistinctBalancedStrings() {
        assertThat(ParenthesesGenerator.generateParentheses(0)).containsExactly("");
        assertBalanced(1, 1);
        assertBalanced(2, 2);
        assertBalanced(3, 5);
        assertBalanced(4, 14);
    }

    @Test
    void rejectsNegativePairCountWithExactException() {
        assertThatThrownBy(() -> ParenthesesGenerator.generateParentheses(-1))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("The number of pairs of parentheses cannot be negative");
    }

    private static void assertBalanced(int pairs, int expected) {
        List<String> results = ParenthesesGenerator.generateParentheses(pairs);
        assertThat(results).hasSize(expected);
        assertThat(new HashSet<>(results)).hasSameSizeAs(results);
        assertThat(results).allSatisfy(value -> {
            assertThat(value).hasSize(pairs * 2);
            int balance = 0;
            for (char character : value.toCharArray()) {
                balance += character == '(' ? 1 : -1;
                assertThat(balance).isGreaterThanOrEqualTo(0);
            }
            assertThat(balance).isZero();
        });
    }
}
