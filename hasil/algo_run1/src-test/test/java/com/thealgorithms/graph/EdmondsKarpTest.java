package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class EdmondsKarpTest {
    @Test
    void computesCanonicalMaximumFlow() {
        int[][] capacities = {
            {0, 16, 13, 0, 0, 0},
            {0, 0, 10, 12, 0, 0},
            {0, 4, 0, 0, 14, 0},
            {0, 0, 9, 0, 0, 20},
            {0, 0, 0, 7, 0, 4},
            {0, 0, 0, 0, 0, 0}
        };
        assertThat(EdmondsKarp.maxFlow(capacities, 0, 5)).isEqualTo(23);
    }

    @Test
    void handlesEqualEndpointsAndUnreachableSink() {
        assertThat(EdmondsKarp.maxFlow(new int[][] {{0}}, 0, 0)).isZero();
        assertThat(EdmondsKarp.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
    }

    @Test
    void rejectsMalformedMatricesNegativeCapacitiesAndInvalidVertices() {
        assertThatIllegalArgumentException().isThrownBy(() -> EdmondsKarp.maxFlow(null, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> EdmondsKarp.maxFlow(new int[][] {{0, 1}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> EdmondsKarp.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> EdmondsKarp.maxFlow(new int[][] {{0}}, 1, 0));
    }
}
