package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class EdmondsTest {
    @Test
    void findsArborescenceWithAndWithoutCycleContraction() {
        List<Edmonds.Edge> acyclic = List.of(
            new Edmonds.Edge(0, 1, 5), new Edmonds.Edge(0, 2, 4),
            new Edmonds.Edge(1, 2, 1), new Edmonds.Edge(2, 1, 2));
        assertThat(Edmonds.findMinimumSpanningArborescence(3, acyclic, 0)).isEqualTo(6);

        List<Edmonds.Edge> cycle = List.of(
            new Edmonds.Edge(0, 1, 10), new Edmonds.Edge(0, 2, 10),
            new Edmonds.Edge(1, 2, 1), new Edmonds.Edge(2, 1, 1));
        assertThat(Edmonds.findMinimumSpanningArborescence(3, cycle, 0)).isEqualTo(11);
    }

    @Test
    void reportsUnreachableAndSingleVertexAndRejectsBadRoot() {
        assertThat(Edmonds.findMinimumSpanningArborescence(1, List.of(), 0)).isZero();
        assertThat(Edmonds.findMinimumSpanningArborescence(3, List.of(new Edmonds.Edge(0, 1, 1)), 0))
            .isEqualTo(-1);
        assertThatThrownBy(() -> Edmonds.findMinimumSpanningArborescence(2, List.of(), 2))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
