package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DinicBehaviorTest {

    @Test
    void computesMaximumFlowAndHandlesZeroFlow() {
        int[][] capacity = {{0, 3, 2, 0}, {0, 0, 1, 2}, {0, 0, 0, 3}, {0, 0, 0, 0}};
        assertThat(Dinic.maxFlow(capacity, 0, 3)).isEqualTo(5);
        assertThat(Dinic.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
        assertThat(Dinic.maxFlow(capacity, 1, 1)).isZero();
    }

    @Test
    void rejectsInvalidCapacityMatricesAndVertices() {
        assertThatThrownBy(() -> Dinic.maxFlow(null, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[0][0], 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0, 1}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0}}, -1, 0)).isInstanceOf(IllegalArgumentException.class);
    }
}
