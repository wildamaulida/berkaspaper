package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class PushRelabelTest {
    @Test
    void computesMaximumFlow() {
        int[][] capacities = {
            {0, 16, 13, 0, 0, 0},
            {0, 0, 10, 12, 0, 0},
            {0, 4, 0, 0, 14, 0},
            {0, 0, 9, 0, 0, 20},
            {0, 0, 0, 7, 0, 4},
            {0, 0, 0, 0, 0, 0}
        };
        assertThat(PushRelabel.maxFlow(capacities, 0, 5)).isEqualTo(23);
    }

    @Test
    void handlesEqualEndpointsAndDisconnectedSink() {
        assertThat(PushRelabel.maxFlow(new int[][] {{0}}, 0, 0)).isZero();
        assertThat(PushRelabel.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
    }

    @Test
    void validatesMatrixAndVertices() {
        assertThatIllegalArgumentException().isThrownBy(() -> PushRelabel.maxFlow(null, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0, 1}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> PushRelabel.maxFlow(new int[][] {{0}}, 0, 1));
    }
}
