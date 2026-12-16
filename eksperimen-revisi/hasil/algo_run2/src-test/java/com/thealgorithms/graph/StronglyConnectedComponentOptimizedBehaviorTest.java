package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.List;
import org.junit.jupiter.api.Test;

class StronglyConnectedComponentOptimizedBehaviorTest {

    @Test
    void countsStrongComponentsIncludingIsolatedVertices() {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, List.of(1));
        graph.put(1, List.of(2));
        graph.put(2, List.of(0, 3));
        graph.put(3, List.of(4));
        graph.put(4, List.of(3));
        graph.put(5, List.of());

        assertThat(new StronglyConnectedComponentOptimized().getOutput(graph, 6)).isEqualTo(3);
        assertThat(new StronglyConnectedComponentOptimized().getOutput(new HashMap<>(), 0)).isZero();
    }

    @Test
    void toleratesMissingAdjacencyEntries() {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, List.of(1));
        assertThat(new StronglyConnectedComponentOptimized().getOutput(graph, 2)).isEqualTo(2);
    }
}
