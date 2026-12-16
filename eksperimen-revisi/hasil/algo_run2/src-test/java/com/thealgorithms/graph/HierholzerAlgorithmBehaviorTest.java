package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.junit.jupiter.api.Test;

class HierholzerAlgorithmBehaviorTest {

    @Test
    void returnsEulerCircuitUsingEachUndirectedEdgeExactlyOnce() {
        Map<Integer, LinkedList<Integer>> graph = new HashMap<>();
        graph.put(0, new LinkedList<>(java.util.List.of(1, 2)));
        graph.put(1, new LinkedList<>(java.util.List.of(0, 2)));
        graph.put(2, new LinkedList<>(java.util.List.of(1, 0)));

        HierholzerAlgorithm solver = new HierholzerAlgorithm(graph);
        assertThat(solver.hasEulerianCircuit()).isTrue();
        java.util.List<Integer> circuit = solver.findEulerianCircuit();
        assertThat(circuit).hasSize(4);
        assertThat(circuit.getFirst()).isEqualTo(circuit.getLast());
        assertThat(circuit.stream().sorted().toList()).isEqualTo(java.util.List.of(0, 0, 1, 2));
        assertThat(graph.get(0)).containsExactly(1, 2);
    }

    @Test
    void handlesEdgelessAndDisconnectedGraphs() {
        assertThat(new HierholzerAlgorithm(null).hasEulerianCircuit()).isTrue();
        assertThat(new HierholzerAlgorithm(null).findEulerianCircuit()).isEmpty();

        Map<Integer, LinkedList<Integer>> isolated = Map.of(7, new LinkedList<>());
        assertThat(new HierholzerAlgorithm(isolated).hasEulerianCircuit()).isTrue();
        assertThat(new HierholzerAlgorithm(isolated).findEulerianCircuit()).containsExactly(7);

        Map<Integer, LinkedList<Integer>> disconnected = new HashMap<>();
        disconnected.put(0, new LinkedList<>(java.util.List.of(1, 1)));
        disconnected.put(1, new LinkedList<>(java.util.List.of(0, 0)));
        disconnected.put(2, new LinkedList<>(java.util.List.of(3, 3)));
        disconnected.put(3, new LinkedList<>(java.util.List.of(2, 2)));
        HierholzerAlgorithm solver = new HierholzerAlgorithm(disconnected);
        assertThat(solver.hasEulerianCircuit()).isFalse();
        assertThat(solver.findEulerianCircuit()).isEmpty();
    }

    @Test
    void rejectsOddDegreeGraph() {
        Map<Integer, LinkedList<Integer>> graph = Map.of(0, new LinkedList<>(java.util.List.of(1)), 1, new LinkedList<>(java.util.List.of(0)));
        assertThat(new HierholzerAlgorithm(graph).hasEulerianCircuit()).isFalse();
    }
}
