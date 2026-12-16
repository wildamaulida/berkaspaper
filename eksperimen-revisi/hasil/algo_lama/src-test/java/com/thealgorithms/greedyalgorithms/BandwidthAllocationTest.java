package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BandwidthAllocationTest {
    @Test
    void maximizesValueForCanonicalAndBoundaryAllocations() {
        assertThat(BandwidthAllocation.maxValue(10, new int[] {3, 5, 7}, new int[] {10, 20, 30})).isEqualTo(42);
        assertThat(BandwidthAllocation.maxValue(0, new int[] {2}, new int[] {9})).isZero();
        assertThat(BandwidthAllocation.maxValue(9, new int[] {1, 2, 3}, new int[] {1, 4, 9})).isEqualTo(14);
        assertThat(BandwidthAllocation.maxValue(20, new int[] {2, 5}, new int[] {4, 10})).isEqualTo(14);
    }

    @Test
    void matchesFractionalRatioOracleForSeededInstancesAndPreservesInputs() {
        Random random = new Random(42);
        for (int trial = 0; trial < 80; trial++) {
            int size = 1 + random.nextInt(7);
            int[] users = new int[size];
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                users[i] = 1 + random.nextInt(9);
                values[i] = random.nextInt(30);
            }
            int bandwidth = random.nextInt(20);
            int[] originalUsers = users.clone();
            int[] originalValues = values.clone();
            assertThat(BandwidthAllocation.maxValue(bandwidth, users, values))
                .isEqualTo(fractionalGreedyOracle(bandwidth, users, values));
            assertThat(users).containsExactly(originalUsers);
            assertThat(values).containsExactly(originalValues);
        }
    }

    @Test
    void mismatchedArraysExposeExactIndexException() {
        assertThatThrownBy(() -> BandwidthAllocation.maxValue(4, new int[] {1, 2}, new int[] {5}))
            .isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }

    private static int fractionalGreedyOracle(int bandwidth, int[] users, int[] values) {
        Integer[] order = new Integer[users.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (first, second) -> Double.compare((double) values[second] / users[second], (double) values[first] / users[first]));
        int total = 0;
        for (int index : order) {
            if (bandwidth >= users[index]) {
                total += values[index];
                bandwidth -= users[index];
            } else {
                total += (int) ((double) values[index] / users[index] * bandwidth);
                break;
            }
        }
        return total;
    }
}
