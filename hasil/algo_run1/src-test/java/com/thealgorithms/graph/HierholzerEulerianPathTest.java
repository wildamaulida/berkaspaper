package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class HierholzerEulerianPathTest {
    @Test
    void findsDirectedEulerianCircuitAndOpenPath() {
        HierholzerEulerianPath.Graph cycle = new HierholzerEulerianPath.Graph(3);
        cycle.addEdge(0, 1);
        cycle.addEdge(1, 2);
        cycle.addEdge(2, 0);
        assertThat(new HierholzerEulerianPath(cycle).findEulerianPath()).containsExactly(0, 1, 2, 0);

        HierholzerEulerianPath.Graph open = new HierholzerEulerianPath.Graph(3);
        open.addEdge(0, 1);
        open.addEdge(1, 2);
        assertThat(new HierholzerEulerianPath(open).findEulerianPath()).containsExactly(0, 1, 2);
        assertThat(open.getEdges(1)).containsExactly(2);
        assertThat(open.getNumNodes()).isEqualTo(3);
    }

    @Test
    void rejectsDisconnectedEdgesAndInvalidDegreeBalances() {
        HierholzerEulerianPath.Graph disconnected = new HierholzerEulerianPath.Graph(4);
        disconnected.addEdge(0, 1);
        disconnected.addEdge(2, 3);
        assertThat(new HierholzerEulerianPath(disconnected).findEulerianPath()).isEmpty();

        HierholzerEulerianPath.Graph invalidDegree = new HierholzerEulerianPath.Graph(3);
        invalidDegree.addEdge(0, 1);
        invalidDegree.addEdge(0, 2);
        assertThat(new HierholzerEulerianPath(invalidDegree).findEulerianPath()).isEmpty();
    }

    @Test
    void handlesNoEdgesAndEmptyGraph() {
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(2)).findEulerianPath())
            .containsExactly(0);
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(0)).findEulerianPath())
            .isEqualTo(List.of());
    }
}
