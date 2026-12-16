package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class TarjanBridgesTest {
    @Test
    void findsBridgesInDisconnectedGraphAndReturnsNormalizedEdges() {
        List<List<Integer>> graph = adjacency(6);
        addUndirected(graph, 0, 1);
        addUndirected(graph, 1, 2);
        addUndirected(graph, 2, 0);
        addUndirected(graph, 2, 3);
        addUndirected(graph, 4, 5);

        assertThat(TarjanBridges.findBridges(6, graph))
            .extracting(edge -> List.of(edge[0], edge[1]))
            .containsExactlyInAnyOrder(List.of(2, 3), List.of(4, 5));
        assertThat(TarjanBridges.findBridges(0, List.of())).isEmpty();
    }

    @Test
    void ignoresSelfLoopsAndValidatesVertexCountAndAdjacencyShape() {
        List<List<Integer>> graph = adjacency(1);
        addUndirected(graph, 0, 0);
        assertThat(TarjanBridges.findBridges(1, graph)).isEmpty();
        assertThatIllegalArgumentException().isThrownBy(() -> TarjanBridges.findBridges(-1, List.of()));
        assertThatIllegalArgumentException().isThrownBy(() -> TarjanBridges.findBridges(1, null));
        assertThatIllegalArgumentException().isThrownBy(() -> TarjanBridges.findBridges(2, adjacency(1)));
    }

    @Test
    @Tag("suspected-bug")
    void parallelEdgesAreNotBridges() {
        List<List<Integer>> graph = adjacency(2);
        graph.get(0).add(1);
        graph.get(0).add(1);
        graph.get(1).add(0);
        graph.get(1).add(0);

        assertThat(TarjanBridges.findBridges(2, graph)).isEmpty();
    }

    private static List<List<Integer>> adjacency(int n) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        return graph;
    }

    private static void addUndirected(List<List<Integer>> graph, int a, int b) {
        graph.get(a).add(b);
        graph.get(b).add(a);
    }
}
