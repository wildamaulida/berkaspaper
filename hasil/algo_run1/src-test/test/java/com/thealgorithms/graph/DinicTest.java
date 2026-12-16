package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class DinicTest {
    private static final int[][] CAPACITIES = {
        {0, 16, 13, 0, 0, 0},
        {0, 0, 10, 12, 0, 0},
        {0, 4, 0, 0, 14, 0},
        {0, 0, 9, 0, 0, 20},
        {0, 0, 0, 7, 0, 4},
        {0, 0, 0, 0, 0, 0}
    };

    @Test
    void computesMaximumFlowWithoutChangingInput() {
        assertThat(Dinic.maxFlow(CAPACITIES, 0, 5)).isEqualTo(23);
        assertThat(CAPACITIES[0][1]).isEqualTo(16);
    }

    @Test
    void handlesEqualEndpointsAndNoAvailablePath() {
        assertThat(Dinic.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
        assertThat(Dinic.maxFlow(new int[][] {{0}}, 0, 0)).isZero();
    }

    @Test
    void rejectsInvalidCapacitiesAndVertices() {
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(null, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(new int[0][0], 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(new int[][] {{0, 1}}, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(new int[][] {{0}}, -1, 0));
    }
}
