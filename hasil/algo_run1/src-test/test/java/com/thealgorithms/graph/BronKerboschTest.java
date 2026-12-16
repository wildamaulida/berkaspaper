package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class BronKerboschTest {
    @Test
    void enumeratesEveryMaximalClique() {
        List<Set<Integer>> graph = List.of(
            Set.of(1, 2), Set.of(0, 2), Set.of(0, 1, 3), Set.of(2), Set.of());

        assertThat(BronKerbosch.findMaximalCliques(graph))
            .containsExactlyInAnyOrder(Set.of(0, 1, 2), Set.of(2, 3), Set.of(4));
    }

    @Test
    void handlesEmptyAndSingletonGraphs() {
        assertThat(BronKerbosch.findMaximalCliques(List.of())).containsExactly(Set.of());
        assertThat(BronKerbosch.findMaximalCliques(List.of(Set.of()))).containsExactly(Set.of(0));
    }

    @Test
    void rejectsNullOrInvalidAdjacency() {
        assertThatIllegalArgumentException().isThrownBy(() -> BronKerbosch.findMaximalCliques(null));
        assertThatIllegalArgumentException()
            .isThrownBy(() -> BronKerbosch.findMaximalCliques(Arrays.asList((Set<Integer>) null)));
        assertThatIllegalArgumentException().isThrownBy(() -> BronKerbosch.findMaximalCliques(List.of(Set.of(1))));
    }
}
