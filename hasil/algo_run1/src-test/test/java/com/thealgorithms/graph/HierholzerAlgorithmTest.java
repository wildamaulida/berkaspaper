package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class HierholzerAlgorithmTest {
    @Test
    void returnsEulerianCircuitUsingEachEdgeOnceWithoutMutatingGraph() {
        Map<Integer, LinkedList<Integer>> graph = new HashMap<>();
        graph.put(0, new LinkedList<>(List.of(1, 2)));
        graph.put(1, new LinkedList<>(List.of(0, 2)));
        graph.put(2, new LinkedList<>(List.of(0, 1)));
        HierholzerAlgorithm algorithm = new HierholzerAlgorithm(graph);

        List<Integer> circuit = algorithm.findEulerianCircuit();
        assertThat(algorithm.hasEulerianCircuit()).isTrue();
        assertThat(circuit).hasSize(4);
        assertThat(circuit.getFirst()).isEqualTo(circuit.getLast());
        assertThat(circuit).contains(0, 1, 2);
        assertThat(graph.get(0)).containsExactly(1, 2);
    }

    @Test
    void rejectsOddDegreeAndDisconnectedNonemptyComponents() {
        HierholzerAlgorithm odd = new HierholzerAlgorithm(Map.of(0, new LinkedList<>(List.of(1)), 1, new LinkedList<>(List.of(0))));
        assertThat(odd.hasEulerianCircuit()).isFalse();
        assertThat(odd.findEulerianCircuit()).isEmpty();

        Map<Integer, LinkedList<Integer>> disconnected = new HashMap<>();
        disconnected.put(0, new LinkedList<>(List.of(1, 1)));
        disconnected.put(1, new LinkedList<>(List.of(0, 0)));
        disconnected.put(2, new LinkedList<>(List.of(3, 3)));
        disconnected.put(3, new LinkedList<>(List.of(2, 2)));
        assertThat(new HierholzerAlgorithm(disconnected).hasEulerianCircuit()).isFalse();
    }

    @Test
    void handlesEmptyAndEdgelessGraphs() {
        assertThat(new HierholzerAlgorithm(null).hasEulerianCircuit()).isTrue();
        assertThat(new HierholzerAlgorithm(null).findEulerianCircuit()).isEmpty();
        assertThat(new HierholzerAlgorithm(Map.of(9, new LinkedList<>())).findEulerianCircuit())
            .containsExactly(9);
    }
}
