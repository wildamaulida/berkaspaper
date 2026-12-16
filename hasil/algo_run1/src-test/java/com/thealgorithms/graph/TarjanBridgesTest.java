package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class TarjanBridgesTest {
    @Test
    void findsBridgeEdgesInDisconnectedGraph() {
        List<List<Integer>> graph = List.of(
            List.of(1), List.of(0, 2), List.of(1), List.of(4), List.of(3));
        assertThat(edges(TarjanBridges.findBridges(5, graph))).containsExactlyInAnyOrder("0-1", "1-2", "3-4");
    }

    @Test
    void findsNoBridgesInCycleAndSupportsEmptyGraph() {
        List<List<Integer>> cycle = List.of(List.of(1, 2), List.of(0, 2), List.of(0, 1));
        assertThat(TarjanBridges.findBridges(3, cycle)).isEmpty();
        assertThat(TarjanBridges.findBridges(0, List.of())).isEmpty();
    }

    @Test
    void rejectsInvalidVertexCountOrAdjacencySize() {
        assertThatIllegalArgumentException().isThrownBy(() -> TarjanBridges.findBridges(-1, List.of()));
        assertThatIllegalArgumentException().isThrownBy(() -> TarjanBridges.findBridges(1, null));
        assertThatIllegalArgumentException().isThrownBy(() -> TarjanBridges.findBridges(2, List.of(List.of())));
    }

    private static Set<String> edges(List<int[]> bridges) {
        return bridges.stream().map(edge -> edge[0] + "-" + edge[1]).collect(Collectors.toSet());
    }
}
