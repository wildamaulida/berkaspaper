package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FractionalKnapsackTest {
    @Test
    void choosesItemsByValueDensityAndTruncatesFractionalValue() {
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50))
            .isEqualTo(240);
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {2, 4}, new int[] {10, 12}, 3)).isEqualTo(13);
    }

    @Test
    void returnsZeroForEmptyItemsOrZeroCapacity() {
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[0], new int[0], 10)).isZero();
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {2}, new int[] {10}, 0)).isZero();
    }
}
