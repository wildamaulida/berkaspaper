package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class OptimalFileMergingTest {

    @Test
    void greedilyMergesTheTwoSmallestFilesFirst() {
        assertThat(OptimalFileMerging.minMergeCost(new int[] {4, 3, 2, 6})).isEqualTo(29);
        assertThat(OptimalFileMerging.minMergeCost(new int[] {1, 1, 1, 1})).isEqualTo(8);
    }

    @Test
    void returnsZeroForFewerThanTwoFiles() {
        assertThat(OptimalFileMerging.minMergeCost(new int[0])).isZero();
        assertThat(OptimalFileMerging.minMergeCost(new int[] {7})).isZero();
    }
}
