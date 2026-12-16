package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class BronKerboschTest {
    @Test
    void findsAllMaximalCliquesIncludingIsolatedVertices() {
        List<Set<Integer>> graph = List.of(
            Set.of(1, 2), Set.of(0, 2, 3), Set.of(0, 1), Set.of(1), Set.of());

        assertThat(BronKerbosch.findMaximalCliques(graph))
            .containsExactlyInAnyOrder(Set.of(0, 1, 2), Set.of(1, 3), Set.of(4));
    }

    @Test
    void emptyGraphHasNoCliquesAndInvalidAdjacencyIsRejected() {
        assertThat(BronKerbosch.findMaximalCliques(List.of())).containsExactly(Set.of());
        assertThatThrownBy(() -> BronKerbosch.findMaximalCliques(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BronKerbosch.findMaximalCliques(java.util.Arrays.asList((Set<Integer>) null)))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BronKerbosch.findMaximalCliques(List.of(Set.of(1))))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
