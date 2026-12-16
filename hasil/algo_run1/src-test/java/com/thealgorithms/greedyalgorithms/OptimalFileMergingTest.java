package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class OptimalFileMergingTest {
    @Test
    void mergesSmallestFilesFirstToMinimizeTotalCost() {
        assertThat(OptimalFileMerging.minMergeCost(new int[] {4, 3, 2, 6})).isEqualTo(29);
        assertThat(OptimalFileMerging.minMergeCost(new int[] {1, 2, 3})).isEqualTo(9);
    }

    @Test
    void returnsZeroForZeroOrOneFile() {
        assertThat(OptimalFileMerging.minMergeCost(new int[0])).isZero();
        assertThat(OptimalFileMerging.minMergeCost(new int[] {11})).isZero();
    }
}
