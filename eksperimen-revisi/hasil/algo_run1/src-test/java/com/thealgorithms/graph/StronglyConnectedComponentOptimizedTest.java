package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.List;
import java.util.Stack;
import org.junit.jupiter.api.Test;

class StronglyConnectedComponentOptimizedTest {
    @Test
    void countsComponentsAcrossCyclesAndOneWayEdges() {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, List.of(1));
        graph.put(1, List.of(2));
        graph.put(2, List.of(0, 3));
        graph.put(3, List.of(4));
        graph.put(4, List.of(3));
        graph.put(5, List.of());

        assertThat(new StronglyConnectedComponentOptimized().getOutput(graph, 6)).isEqualTo(3);
    }

    @Test
    void handlesEmptyGraphAndMissingAdjacencyEntries() {
        StronglyConnectedComponentOptimized algorithm = new StronglyConnectedComponentOptimized();
        assertThat(algorithm.getOutput(new HashMap<>(), 0)).isZero();
        assertThat(algorithm.getOutput(new HashMap<>(), 3)).isEqualTo(3);
    }

    @Test
    void publicDepthFirstHelpersRecordAndCollectReachableNodes() {
        StronglyConnectedComponentOptimized algorithm = new StronglyConnectedComponentOptimized();
        HashMap<Integer, List<Integer>> forward = new HashMap<>();
        forward.put(0, List.of(1));
        forward.put(1, List.of());
        int[] visited = {-1, -1};
        Stack<Integer> finishOrder = new Stack<>();
        algorithm.btrack(forward, visited, finishOrder, 0);
        assertThat(visited).containsExactly(1, 1);
        assertThat(finishOrder).containsExactly(1, 0);

        int[] reverseVisited = {-1, -1};
        java.util.ArrayList<Integer> component = new java.util.ArrayList<>();
        algorithm.btrack2(forward, reverseVisited, 0, component);
        assertThat(component).containsExactly(0, 1);
    }
}
