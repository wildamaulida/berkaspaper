package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class PushRelabelTest {
    @Test
    void computesMaximumFlowAcrossMultipleRoutes() {
        int[][] capacity = {
            {0, 3, 2, 0}, {0, 0, 1, 2}, {0, 0, 0, 3}, {0, 0, 0, 0}
        };
        assertThat(PushRelabel.maxFlow(capacity, 0, 3)).isEqualTo(5);
        assertThat(PushRelabel.maxFlow(new int[][] {{0, 4}, {0, 0}}, 0, 1)).isEqualTo(4);
        assertThat(PushRelabel.maxFlow(new int[][] {{0}}, 0, 0)).isZero();
        assertThat(PushRelabel.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
    }

    @Test
    void rejectsInvalidCapacitiesAndVertices() {
        assertThatThrownBy(() -> PushRelabel.maxFlow(null, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[0][0], 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0, 1}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0, 0}, {0}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0}}, -1, 0)).isInstanceOf(IllegalArgumentException.class);
    }
}
