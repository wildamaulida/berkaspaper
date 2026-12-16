package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ZeroOneBfsTest {
    @Test
    void computesZeroOneShortestDistancesAndIgnoresMalformedEdges() {
        List<List<int[]>> graph = new ArrayList<>();
        graph.add(new ArrayList<>(List.of(new int[] {1, 1}, new int[] {2, 0}, new int[] {-1, 0}, new int[] {9, 0})));
        graph.add(new ArrayList<>(List.of(new int[] {3, 1})));
        graph.add(new ArrayList<>(List.of(new int[] {1, 0}, new int[] {3, 1})));
        graph.add(null);
        graph.get(0).add(null);
        graph.get(0).add(new int[] {1});

        assertThat(ZeroOneBfs.shortestPaths(4, graph, 0)).containsExactly(0, 0, 0, 1);
    }

    @Test
    void validatesSourceAndEdgeWeights() {
        assertThatThrownBy(() -> ZeroOneBfs.shortestPaths(-1, List.of(), 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ZeroOneBfs.shortestPaths(2, List.of(List.of(), List.of()), 2))
            .isInstanceOf(IllegalArgumentException.class);
        List<List<int[]>> graph = List.of(List.of(new int[] {1, 2}), List.of());
        assertThatThrownBy(() -> ZeroOneBfs.shortestPaths(2, graph, 0)).isInstanceOf(IllegalArgumentException.class);
    }
}
