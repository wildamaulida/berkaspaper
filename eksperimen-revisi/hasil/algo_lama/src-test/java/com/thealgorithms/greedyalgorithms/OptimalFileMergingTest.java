package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.PriorityQueue;
import java.util.Random;
import org.junit.jupiter.api.Test;

class OptimalFileMergingTest {
    @Test
    void computesCanonicalCostsAndHandlesShortInputs() {
        assertThat(OptimalFileMerging.minMergeCost(new int[] {4, 3, 2, 6})).isEqualTo(29);
        assertThat(OptimalFileMerging.minMergeCost(new int[0])).isZero();
        assertThat(OptimalFileMerging.minMergeCost(new int[] {9})).isZero();
        assertThat(OptimalFileMerging.minMergeCost(new int[] {1, 2, 3})).isEqualTo(9);
    }

    @Test
    void seededInputsMatchIndependentPriorityQueueOracleAndRemainUnchanged() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] files = new int[random.nextInt(9)];
            for (int i = 0; i < files.length; i++) {
                files[i] = random.nextInt(50);
            }
            int[] original = files.clone();
            assertThat(OptimalFileMerging.minMergeCost(files)).isEqualTo(oracle(files));
            assertThat(files).containsExactly(original);
        }
    }

    @Test
    void nullInputThrowsExactNullPointerException() {
        assertThatThrownBy(() -> OptimalFileMerging.minMergeCost(null)).isInstanceOf(NullPointerException.class);
    }

    private static int oracle(int[] files) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int file : files) {
            queue.add(file);
        }
        int cost = 0;
        while (queue.size() > 1) {
            int merged = queue.remove() + queue.remove();
            cost += merged;
            queue.add(merged);
        }
        return cost;
    }
}
