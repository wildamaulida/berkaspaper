package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StoerWagnerTest {
    @Test
    void findsMinimumCutOfWeightedUndirectedGraph() {
        int[][] graph = {{0, 3, 1}, {3, 0, 2}, {1, 2, 0}};
        assertThat(new StoerWagner().findMinCut(graph)).isEqualTo(3);
        assertThat(graph[0]).containsExactly(0, 3, 1);
    }

    @Test
    void handlesSmallAndDisconnectedGraphs() {
        StoerWagner algorithm = new StoerWagner();
        assertThat(algorithm.findMinCut(new int[0][0])).isZero();
        assertThat(algorithm.findMinCut(new int[][] {{0}})).isZero();
        assertThat(algorithm.findMinCut(new int[][] {{0, 0}, {0, 0}})).isZero();
    }
}
