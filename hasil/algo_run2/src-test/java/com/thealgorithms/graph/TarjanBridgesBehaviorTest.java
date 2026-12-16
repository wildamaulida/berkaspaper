package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class TarjanBridgesBehaviorTest {

    @Test
    void findsBridgesAcrossDisconnectedComponents() {
        List<List<Integer>> graph =
            List.of(List.of(1), List.of(0, 2), List.of(1), List.of(4), List.of(3), List.of());

        assertThat(TarjanBridges.findBridges(6, graph).stream().map(TarjanBridgesBehaviorTest::edge).collect(Collectors.toSet()))
            .containsExactlyInAnyOrder("0-1", "1-2", "3-4");
    }

    @Test
    void handlesEmptyAndCycleGraphsAndRejectsBadSizes() {
        assertThat(TarjanBridges.findBridges(0, List.of())).isEmpty();
        assertThat(TarjanBridges.findBridges(3, List.of(List.of(1, 2), List.of(0, 2), List.of(0, 1)))).isEmpty();
        assertThatThrownBy(() -> TarjanBridges.findBridges(-1, List.of())).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TarjanBridges.findBridges(1, null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TarjanBridges.findBridges(2, List.of(List.of()))).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void parallelEdgesDoNotFormABridge() {
        List<List<Integer>> graph = List.of(List.of(1, 1), List.of(0, 0));
        assertThat(TarjanBridges.findBridges(2, graph)).isEmpty();
    }

    private static String edge(int[] edge) {
        return edge[0] + "-" + edge[1];
    }
}
