package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class HierholzerAlgorithmTest {
    @Test
    void findsUndirectedCircuitWithoutChangingGraph() {
        Map<Integer, LinkedList<Integer>> graph = new HashMap<>();
        graph.put(0, new LinkedList<>(List.of(1, 2)));
        graph.put(1, new LinkedList<>(List.of(0, 2)));
        graph.put(2, new LinkedList<>(List.of(1, 0)));
        HierholzerAlgorithm solver = new HierholzerAlgorithm(graph);

        List<Integer> circuit = solver.findEulerianCircuit();
        assertThat(solver.hasEulerianCircuit()).isTrue();
        assertThat(circuit).hasSize(4).containsExactly(circuit.getFirst(), circuit.get(1), circuit.get(2), circuit.getFirst());
        assertThat(graph.get(0)).containsExactly(1, 2);
        assertThat(circuit.subList(0, 3)).containsExactlyInAnyOrder(0, 1, 2);
    }

    @Test
    void rejectsOddOrDisconnectedEdgeComponentsAndHandlesEdgelessGraphs() {
        Map<Integer, LinkedList<Integer>> odd = new HashMap<>();
        odd.put(0, new LinkedList<>(List.of(1)));
        odd.put(1, new LinkedList<>(List.of(0)));
        odd.put(2, new LinkedList<>());
        assertThat(new HierholzerAlgorithm(odd).hasEulerianCircuit()).isFalse();
        assertThat(new HierholzerAlgorithm(odd).findEulerianCircuit()).isEmpty();

        Map<Integer, LinkedList<Integer>> disconnected = new HashMap<>();
        disconnected.put(0, new LinkedList<>(List.of(1, 1)));
        disconnected.put(1, new LinkedList<>(List.of(0, 0)));
        disconnected.put(2, new LinkedList<>(List.of(3, 3)));
        disconnected.put(3, new LinkedList<>(List.of(2, 2)));
        assertThat(new HierholzerAlgorithm(disconnected).hasEulerianCircuit()).isFalse();
        assertThat(new HierholzerAlgorithm(new HashMap<>()).findEulerianCircuit()).isEmpty();
        assertThat(new HierholzerAlgorithm(null).hasEulerianCircuit()).isTrue();
        assertThat(new HierholzerAlgorithm(new HashMap<>(Map.of(7, new LinkedList<>()))).findEulerianCircuit())
            .containsExactly(7);
    }
}
