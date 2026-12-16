package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class HierholzerEulerianPathTest {
    @Test
    void returnsEulerPathUsingEveryDirectedEdgeOnce() {
        HierholzerEulerianPath.Graph graph = new HierholzerEulerianPath.Graph(3);
        graph.addEdge(0, 1);
        graph.addEdge(0, 1);
        graph.addEdge(1, 0);
        graph.addEdge(1, 2);
        graph.addEdge(2, 1);
        List<Integer> path = new HierholzerEulerianPath(graph).findEulerianPath();

        assertThat(path).containsExactly(0, 1, 0, 1, 2, 1);
        assertThat(graph.getEdges(0)).containsExactly(1, 1);
        assertThat(graph.getNumNodes()).isEqualTo(3);
    }

    @Test
    void handlesCircuitDisconnectedEdgesAndEmptyInputs() {
        HierholzerEulerianPath.Graph circuit = new HierholzerEulerianPath.Graph(2);
        circuit.addEdge(0, 1);
        circuit.addEdge(1, 0);
        assertThat(new HierholzerEulerianPath(circuit).findEulerianPath())
            .containsExactly(0, 1, 0);

        HierholzerEulerianPath.Graph disconnected = new HierholzerEulerianPath.Graph(4);
        disconnected.addEdge(0, 1);
        disconnected.addEdge(1, 0);
        disconnected.addEdge(2, 3);
        disconnected.addEdge(3, 2);
        assertThat(new HierholzerEulerianPath(disconnected).findEulerianPath()).isEmpty();
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(0))
            .findEulerianPath()).isEmpty();
        assertThat(new HierholzerEulerianPath(new HierholzerEulerianPath.Graph(1))
            .findEulerianPath()).containsExactly(0);
    }
}
