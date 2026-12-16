package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class EdmondsKarpTest {
    @Test
    void computesFlowThatRequiresResidualRerouting() {
        int[][] capacity = {
            {0, 3, 2, 0},
            {0, 0, 1, 2},
            {0, 1, 0, 3},
            {0, 0, 0, 0}
        };

        assertThat(EdmondsKarp.maxFlow(capacity, 0, 3)).isEqualTo(5);
        assertThat(EdmondsKarp.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
        assertThat(EdmondsKarp.maxFlow(new int[][] {{4}}, 0, 0)).isZero();
    }

    @Test
    void rejectsMalformedOrNegativeCapacitiesAndInvalidVertices() {
        assertThatIllegalArgumentException().isThrownBy(() -> EdmondsKarp.maxFlow(null, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(
            () -> EdmondsKarp.maxFlow(new int[][] {{0, 1}, {0}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(
            () -> EdmondsKarp.maxFlow(new int[][] {{0, -1}, {0, 0}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(
            () -> EdmondsKarp.maxFlow(new int[][] {{0}}, 0, 1));
    }
}
