package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StoerWagnerBehaviorTest {

    @Test
    void findsGlobalMinimumCutOfWeightedGraph() {
        int[][] triangle = {{0, 3, 2}, {3, 0, 4}, {2, 4, 0}};
        assertThat(new StoerWagner().findMinCut(triangle)).isEqualTo(5);
    }

    @Test
    void handlesSingletonAndDisconnectedGraphs() {
        assertThat(new StoerWagner().findMinCut(new int[][] {{0}})).isZero();
        assertThat(new StoerWagner().findMinCut(new int[][] {{0, 0}, {0, 0}})).isZero();
    }
}
