package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ZeroOneBfsBehaviorTest {

    @Test
    void computesZeroOneShortestDistancesAndLeavesDisconnectedVerticesInfinite() {
        List<List<int[]>> graph = new ArrayList<>();
        graph.add(List.of(new int[] {1, 1}, new int[] {2, 0}));
        graph.add(List.of(new int[] {3, 1}));
        graph.add(List.of(new int[] {1, 0}, new int[] {3, 1}));
        graph.add(List.of());
        graph.add(List.of());

        assertThat(ZeroOneBfs.shortestPaths(5, graph, 0))
            .containsExactly(0, 0, 0, 1, Integer.MAX_VALUE);
        assertThat(ZeroOneBfs.shortestPaths(1, List.of(List.of()), 0)).containsExactly(0);
    }

    @Test
    void ignoresMalformedOrOutOfRangeEdgesAndRejectsInvalidWeightsAndSources() {
        List<List<int[]>> graph = new ArrayList<>();
        graph.add(List.of(new int[] {1}, new int[] {5, 1}));
        graph.add(List.of(new int[] {0, 2}));
        assertThat(ZeroOneBfs.shortestPaths(2, graph, 0)).containsExactly(0, Integer.MAX_VALUE);

        List<List<int[]>> invalidWeight = List.of(List.of(new int[] {0, 2}));
        assertThatThrownBy(() -> ZeroOneBfs.shortestPaths(1, invalidWeight, 0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ZeroOneBfs.shortestPaths(0, List.of(), 0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ZeroOneBfs.shortestPaths(-1, List.of(), 0))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
