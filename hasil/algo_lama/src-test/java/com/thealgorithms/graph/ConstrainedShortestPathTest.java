package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class ConstrainedShortestPathTest {
    @Test
    void selectsCheapestFeasibleRouteAndExposesInnerGraphEdges() {
        ConstrainedShortestPath.Graph graph = new ConstrainedShortestPath.Graph(4);
        graph.addEdge(0, 1, 2, 2);
        graph.addEdge(1, 3, 2, 2);
        graph.addEdge(0, 2, 1, 1);
        graph.addEdge(2, 3, 8, 1);
        graph.addEdge(0, 3, 1, 5);

        assertThat(new ConstrainedShortestPath(graph, 4).solve(0, 3)).isEqualTo(4);
        assertThat(graph.getNumNodes()).isEqualTo(4);
        assertThat(graph.getEdges(0))
            .extracting(
                ConstrainedShortestPath.Graph.Edge::from,
                ConstrainedShortestPath.Graph.Edge::to,
                ConstrainedShortestPath.Graph.Edge::cost,
                ConstrainedShortestPath.Graph.Edge::resource)
            .containsExactly(
                org.assertj.core.groups.Tuple.tuple(0, 1, 2, 2),
                org.assertj.core.groups.Tuple.tuple(0, 2, 1, 1),
                org.assertj.core.groups.Tuple.tuple(0, 3, 1, 5));
    }

    @Test
    void handlesZeroResourceAndReportsUnreachableTargets() {
        ConstrainedShortestPath.Graph graph = new ConstrainedShortestPath.Graph(2);
        graph.addEdge(0, 1, 0, 0);

        assertThat(new ConstrainedShortestPath(graph, 0).solve(0, 1)).isZero();
        assertThat(new ConstrainedShortestPath(graph, 0).solve(1, 0)).isEqualTo(-1);
        assertThat(new ConstrainedShortestPath(graph, 2).solve(1, 1)).isZero();
    }
}
