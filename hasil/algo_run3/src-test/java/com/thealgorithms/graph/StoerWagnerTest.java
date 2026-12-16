package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StoerWagnerTest {
    @Test
    void findsGlobalCutAndHandlesDisconnectedAndSmallGraphs() {
        int[][] graph = {
            {0, 2, 3, 0},
            {2, 0, 1, 4},
            {3, 1, 0, 2},
            {0, 4, 2, 0}
        };
        assertThat(new StoerWagner().findMinCut(graph)).isEqualTo(5);
        assertThat(new StoerWagner().findMinCut(new int[][] {{0, 0}, {0, 0}})).isZero();
        assertThat(new StoerWagner().findMinCut(new int[][] {{0}})).isZero();
        assertThat(new StoerWagner().findMinCut(new int[0][0])).isZero();
    }
}
