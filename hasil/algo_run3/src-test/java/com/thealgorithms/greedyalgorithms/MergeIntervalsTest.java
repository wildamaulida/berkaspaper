package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MergeIntervalsTest {

    @Test
    void mergesOverlappingAndTouchingIntervals() {
        int[][] intervals = {{8, 10}, {1, 3}, {2, 6}, {6, 8}, {15, 18}};

        int[][] merged = MergeIntervals.merge(intervals);

        assertThat(merged.length).isEqualTo(2);
        assertThat(merged[0]).containsExactly(1, 10);
        assertThat(merged[1]).containsExactly(15, 18);
    }

    @Test
    void keepsDisjointAndDuplicateIntervalsAndHandlesEmptyInput() {
        int[][] merged = MergeIntervals.merge(new int[][] {{-3, -1}, {2, 4}, {2, 4}});

        assertThat(merged.length).isEqualTo(2);
        assertThat(merged[0]).containsExactly(-3, -1);
        assertThat(merged[1]).containsExactly(2, 4);
        assertThat(MergeIntervals.merge(new int[0][])).isEmpty();
    }
}
