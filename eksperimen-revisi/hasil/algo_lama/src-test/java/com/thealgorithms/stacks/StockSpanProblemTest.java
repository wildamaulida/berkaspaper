package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class StockSpanProblemTest {
    @Test
    void matchesBruteForceForCanonicalEqualSortedAndNegativePrices() {
        int[][] samples = {{100, 80, 60, 70, 60, 75, 85}, {}, {9}, {1, 2, 3, 4}, {4, 3, 2, 1}, {-3, -3, -5, 0}};
        for (int[] prices : samples) {
            assertThat(StockSpanProblem.calculateSpan(prices)).containsExactly(bruteForce(prices));
        }
        assertThat(StockSpanProblem.calculateSpan(new int[] {100, 80, 60, 70, 60, 75, 85}))
            .containsExactly(1, 1, 1, 2, 1, 4, 6);
    }

    @Test
    void rejectsNullWithDocumentedMessage() {
        assertThatIllegalArgumentException().isThrownBy(() -> StockSpanProblem.calculateSpan(null))
            .withMessage("Input prices cannot be null");
    }

    private static int[] bruteForce(int[] prices) {
        int[] expected = new int[prices.length];
        for (int day = 0; day < prices.length; day++) {
            int span = 1;
            for (int previous = day - 1; previous >= 0 && prices[previous] <= prices[day]; previous--) {
                span++;
            }
            expected[day] = span;
        }
        return expected;
    }
}
