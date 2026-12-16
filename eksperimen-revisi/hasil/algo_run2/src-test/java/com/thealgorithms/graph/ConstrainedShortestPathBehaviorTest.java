package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ConstrainedShortestPathBehaviorTest {

    @Test
    void choosesCheapestFeasibleRouteAndReportsUnreachableTargets() {
        ConstrainedShortestPath.Graph graph = new ConstrainedShortestPath.Graph(4);
        graph.addEdge(0, 1, 4, 1);
        graph.addEdge(1, 3, 2, 1);
        graph.addEdge(0, 2, 1, 1);
        graph.addEdge(2, 3, 8, 1);

        assertThat(new ConstrainedShortestPath(graph, 2).solve(0, 3)).isEqualTo(6);
        assertThat(new ConstrainedShortestPath(graph, 1).solve(0, 3)).isEqualTo(-1);
        assertThat(new ConstrainedShortestPath(graph, 2).solve(0, 0)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void zeroResourceEdgesShouldPropagateIndependentOfVertexOrdering() {
        ConstrainedShortestPath.Graph graph = new ConstrainedShortestPath.Graph(4);
        graph.addEdge(0, 3, 1, 0);
        graph.addEdge(3, 1, 1, 0);
        graph.addEdge(1, 2, 1, 0);

        assertThat(new ConstrainedShortestPath(graph, 0).solve(0, 2)).isEqualTo(3);
    }
}
