package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class FractionalKnapsackTest {

    @Test
    void maximizesValueWithWholeAndFractionalItems() {
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50))
            .isEqualTo(240);
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {5, 10}, new int[] {30, 40}, 8)).isEqualTo(42);
    }

    @Test
    void handlesNoCapacityAndNoItems() {
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {4}, new int[] {10}, 0)).isZero();
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[0], new int[0], 10)).isZero();
    }

    @Test
    void rejectsValueArrayShorterThanWeightArrayByFailingAtAccess() {
        assertThatThrownBy(() -> FractionalKnapsack.fractionalKnapsack(new int[] {1, 2}, new int[] {5}, 3))
            .isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}
