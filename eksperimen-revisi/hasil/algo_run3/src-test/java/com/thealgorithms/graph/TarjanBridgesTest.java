package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TarjanBridgesTest {
    @Test
    void findsBridgesAcrossDisconnectedGraphButNotCycleEdges() {
        List<List<Integer>> graph = List.of(
            List.of(1), List.of(0, 2, 3), List.of(1, 3), List.of(1, 2),
            List.of(5), List.of(4), List.of());
        assertThat(TarjanBridges.findBridges(7, graph))
            .extracting(edge -> List.of(edge[0], edge[1]))
            .containsExactlyInAnyOrder(List.of(0, 1), List.of(4, 5));
        assertThat(TarjanBridges.findBridges(0, List.of())).isEmpty();
    }

    @Test
    void validatesVertexCountAndAdjacencySize() {
        assertThatThrownBy(() -> TarjanBridges.findBridges(-1, List.of())).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TarjanBridges.findBridges(1, null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TarjanBridges.findBridges(2, new ArrayList<>(List.of(List.of()))))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
