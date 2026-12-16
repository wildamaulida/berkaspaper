package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class FractionalKnapsackTest {
    @Test
    void maximizesFractionalValueForCanonicalAndBoundaryCases() {
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50)).isEqualTo(240);
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {2}, new int[] {7}, 0)).isZero();
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {2, 3}, new int[] {4, 6}, 5)).isEqualTo(10);
        assertThat(FractionalKnapsack.fractionalKnapsack(new int[] {1, 3}, new int[] {1, 9}, 2)).isEqualTo(6);
    }

    @Test
    void seededInputsMatchIndependentFractionalOracleAndRemainUnchanged() {
        Random random = new Random(42);
        for (int trial = 0; trial < 80; trial++) {
            int size = 1 + random.nextInt(7);
            int[] weights = new int[size];
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                weights[i] = 1 + random.nextInt(10);
                values[i] = random.nextInt(30);
            }
            int capacity = random.nextInt(25);
            int[] originalWeights = weights.clone();
            int[] originalValues = values.clone();
            assertThat(FractionalKnapsack.fractionalKnapsack(weights, values, capacity))
                .isEqualTo(oracle(weights, values, capacity));
            assertThat(weights).containsExactly(originalWeights);
            assertThat(values).containsExactly(originalValues);
        }
    }

    @Test
    void unequalArrayLengthsThrowExactIndexException() {
        assertThatThrownBy(() -> FractionalKnapsack.fractionalKnapsack(new int[] {1, 2}, new int[] {3}, 2))
            .isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }

    private static int oracle(int[] weights, int[] values, int capacity) {
        Integer[] order = new Integer[weights.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (first, second) -> Double.compare((double) values[second] / weights[second], (double) values[first] / weights[first]));
        int total = 0;
        for (int index : order) {
            if (capacity >= weights[index]) {
                total += values[index];
                capacity -= weights[index];
            } else {
                total += (int) ((double) values[index] / weights[index] * capacity);
                break;
            }
        }
        return total;
    }
}
