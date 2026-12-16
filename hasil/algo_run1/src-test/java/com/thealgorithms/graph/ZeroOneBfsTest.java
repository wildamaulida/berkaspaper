package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class ZeroOneBfsTest {
    @Test
    void computesShortestDistancesIncludingZeroWeightEdges() {
        List<List<int[]>> graph = Arrays.asList(
            List.of(new int[] {1, 1}, new int[] {2, 0}),
            List.of(new int[] {3, 1}),
            List.of(new int[] {1, 0}, new int[] {3, 1}),
            List.of(),
            List.of());
        assertThat(ZeroOneBfs.shortestPaths(5, graph, 0))
            .containsExactly(0, 0, 0, 1, Integer.MAX_VALUE);
    }

    @Test
    void ignoresMalformedAndOutOfRangeEdges() {
        List<List<int[]>> graph = new ArrayList<>();
        graph.add(Arrays.asList(new int[] {3, 0}, new int[] {-1, 1}, new int[] {1}, null));
        graph.add(List.of());
        assertThat(ZeroOneBfs.shortestPaths(2, graph, 0)).containsExactly(0, Integer.MAX_VALUE);
    }

    @Test
    void rejectsInvalidSourceAndEdgeWeights() {
        assertThatIllegalArgumentException().isThrownBy(() -> ZeroOneBfs.shortestPaths(0, List.of(), 0));
        assertThatIllegalArgumentException().isThrownBy(() -> ZeroOneBfs.shortestPaths(-1, List.of(), 0));
        assertThatIllegalArgumentException().isThrownBy(() -> ZeroOneBfs.shortestPaths(
            1, List.of(List.of(new int[] {0, 2})), 0));
    }
}
