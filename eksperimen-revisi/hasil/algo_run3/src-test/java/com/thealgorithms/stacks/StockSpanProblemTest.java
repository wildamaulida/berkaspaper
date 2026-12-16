package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class StockSpanProblemTest {
    @Test
    void calculatesSpansIncludingEqualAndIncreasingPrices() {
        assertThat(StockSpanProblem.calculateSpan(new int[] {100, 80, 60, 70, 60, 75, 85}))
            .containsExactly(1, 1, 1, 2, 1, 4, 6);
        assertThat(StockSpanProblem.calculateSpan(new int[] {5, 5, 5})).containsExactly(1, 2, 3);
        assertThat(StockSpanProblem.calculateSpan(new int[] {1, 2, 3})).containsExactly(1, 2, 3);
        assertThat(StockSpanProblem.calculateSpan(new int[0])).isEmpty();
    }

    @Test
    void rejectsNullPrices() {
        assertThatIllegalArgumentException().isThrownBy(() -> StockSpanProblem.calculateSpan(null));
    }
}
