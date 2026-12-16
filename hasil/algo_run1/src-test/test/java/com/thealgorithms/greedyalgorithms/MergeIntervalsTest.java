package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MergeIntervalsTest {
    @Test
    void mergesOverlappingAndTouchingIntervals() {
        assertThat(MergeIntervals.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {10, 12}, {15, 18}}))
            .isEqualTo(new int[][] {{1, 6}, {8, 12}, {15, 18}});
    }

    @Test
    void handlesEmptyAndSingleIntervalInputs() {
        assertThat(MergeIntervals.merge(new int[0][])).isEmpty();
        assertThat(MergeIntervals.merge(new int[][] {{4, 7}})).isEqualTo(new int[][] {{4, 7}});
    }
}
