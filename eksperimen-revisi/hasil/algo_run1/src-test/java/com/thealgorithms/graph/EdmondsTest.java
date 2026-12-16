package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;

class EdmondsTest {
    @Test
    void findsMinimumArborescenceWithoutCycles() {
        List<Edmonds.Edge> edges = List.of(
            new Edmonds.Edge(0, 1, 5), new Edmonds.Edge(0, 2, 4),
            new Edmonds.Edge(1, 2, 1), new Edmonds.Edge(2, 1, 2));
        assertThat(Edmonds.findMinimumSpanningArborescence(3, edges, 0)).isEqualTo(6);
    }

    @Test
    void contractsCyclesAndReportsUnreachableVertices() {
        List<Edmonds.Edge> cyclic = List.of(
            new Edmonds.Edge(0, 1, 5), new Edmonds.Edge(0, 2, 5),
            new Edmonds.Edge(1, 2, 1), new Edmonds.Edge(2, 1, 1),
            new Edmonds.Edge(1, 3, 10), new Edmonds.Edge(2, 3, 1));
        assertThat(Edmonds.findMinimumSpanningArborescence(4, cyclic, 0)).isEqualTo(7);
        assertThat(Edmonds.findMinimumSpanningArborescence(3, List.of(new Edmonds.Edge(0, 1, 1)), 0))
            .isEqualTo(-1);
    }

    @Test
    void handlesSingleVertexAndInvalidRoot() {
        assertThat(Edmonds.findMinimumSpanningArborescence(1, List.of(), 0)).isZero();
        assertThatIllegalArgumentException()
            .isThrownBy(() -> Edmonds.findMinimumSpanningArborescence(2, List.of(), 2));
    }
}
