package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ConstrainedShortestPathTest {
    @Test
    void choosesMinimumCostPathWithinResourceLimit() {
        ConstrainedShortestPath.Graph graph = new ConstrainedShortestPath.Graph(4);
        graph.addEdge(0, 1, 2, 2);
        graph.addEdge(1, 3, 2, 2);
        graph.addEdge(0, 2, 1, 1);
        graph.addEdge(2, 3, 8, 1);
        graph.addEdge(0, 3, 20, 0);

        assertThat(graph.getNumNodes()).isEqualTo(4);
        assertThat(graph.getEdges(0)).containsExactly(
            new ConstrainedShortestPath.Graph.Edge(0, 1, 2, 2),
            new ConstrainedShortestPath.Graph.Edge(0, 2, 1, 1),
            new ConstrainedShortestPath.Graph.Edge(0, 3, 20, 0));
        assertThat(new ConstrainedShortestPath(graph, 4).solve(0, 3)).isEqualTo(4);
        assertThat(new ConstrainedShortestPath(graph, 2).solve(0, 3)).isEqualTo(9);
    }

    @Test
    void handlesUnreachableAndSameStartAndTarget() {
        ConstrainedShortestPath.Graph graph = new ConstrainedShortestPath.Graph(2);
        assertThat(new ConstrainedShortestPath(graph, 3).solve(0, 1)).isEqualTo(-1);
        assertThat(new ConstrainedShortestPath(graph, 3).solve(1, 1)).isZero();
    }
}
