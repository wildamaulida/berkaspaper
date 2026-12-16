package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DinicTest {
    @Test
    void computesMaximumFlowAndDoesNotMutateInput() {
        int[][] capacity = {
            {0, 3, 2, 0}, {0, 0, 1, 2}, {0, 0, 0, 3}, {0, 0, 0, 0}
        };
        int[][] original = {
            {0, 3, 2, 0}, {0, 0, 1, 2}, {0, 0, 0, 3}, {0, 0, 0, 0}
        };
        assertThat(Dinic.maxFlow(capacity, 0, 3)).isEqualTo(5);
        for (int i = 0; i < capacity.length; i++) {
            assertThat(capacity[i]).containsExactly(original[i]);
        }
        assertThat(Dinic.maxFlow(new int[][] {{0}}, 0, 0)).isZero();
        assertThat(Dinic.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
    }

    @Test
    void rejectsMalformedCapacitiesAndVertices() {
        assertThatThrownBy(() -> Dinic.maxFlow(null, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[0][0], 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0, 1}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0, 0}, {0}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0}}, -1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Dinic.maxFlow(new int[][] {{0}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
    }
}
