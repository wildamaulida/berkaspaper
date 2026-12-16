package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class HierholzerAlgorithmTest {
    @Test
    void findsEulerianCircuitAcrossParallelEdgesAndPreservesInput() {
        Map<Integer, LinkedList<Integer>> graph = new HashMap<>();
        graph.put(0, new LinkedList<>(List.of(1, 1)));
        graph.put(1, new LinkedList<>(List.of(0, 0)));
        HierholzerAlgorithm solver = new HierholzerAlgorithm(graph);

        assertThat(solver.hasEulerianCircuit()).isTrue();
        List<Integer> circuit = solver.findEulerianCircuit();
        assertThat(circuit).hasSize(3).first().isEqualTo(circuit.getLast());
        assertThat(circuit).containsExactlyInAnyOrder(0, 1, 0);
        assertThat(graph.get(0)).containsExactly(1, 1);
        assertThat(graph.get(1)).containsExactly(0, 0);
    }

    @Test
    void rejectsOddOrDisconnectedEdgeComponentsAndHandlesEdgelessGraphs() {
        Map<Integer, LinkedList<Integer>> odd = new HashMap<>();
        odd.put(0, new LinkedList<>(List.of(1)));
        odd.put(1, new LinkedList<>(List.of(0)));
        assertThat(new HierholzerAlgorithm(odd).hasEulerianCircuit()).isFalse();
        assertThat(new HierholzerAlgorithm(odd).findEulerianCircuit()).isEmpty();

        Map<Integer, LinkedList<Integer>> edgeless = Map.of(7, new LinkedList<>());
        assertThat(new HierholzerAlgorithm(edgeless).hasEulerianCircuit()).isTrue();
        assertThat(new HierholzerAlgorithm(edgeless).findEulerianCircuit()).containsExactly(7);
        assertThat(new HierholzerAlgorithm(null).findEulerianCircuit()).isEmpty();
    }
}
