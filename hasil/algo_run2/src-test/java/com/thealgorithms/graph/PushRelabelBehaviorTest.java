package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class PushRelabelBehaviorTest {

    @Test
    void computesMaximumFlowAcrossMultipleRoutes() {
        int[][] capacity = {{0, 3, 2, 0}, {0, 0, 1, 2}, {0, 0, 0, 3}, {0, 0, 0, 0}};
        assertThat(PushRelabel.maxFlow(capacity, 0, 3)).isEqualTo(5);
        assertThat(PushRelabel.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
        assertThat(PushRelabel.maxFlow(capacity, 2, 2)).isZero();
    }

    @Test
    void rejectsMalformedInput() {
        assertThatThrownBy(() -> PushRelabel.maxFlow(null, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[0][0], 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0, 1}}, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0}}, -1, 0))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
