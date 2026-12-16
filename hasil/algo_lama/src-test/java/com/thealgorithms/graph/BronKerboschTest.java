package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class BronKerboschTest {
    @Test
    void findsEveryMaximalCliqueInOverlappingTriangleGraph() {
        List<Set<Integer>> adjacency =
            List.of(Set.of(1, 2), Set.of(0, 2, 3), Set.of(0, 1, 3), Set.of(1, 2));
        Set<Set<Integer>> actual = new HashSet<>(BronKerbosch.findMaximalCliques(adjacency));

        assertThat(actual).containsExactlyInAnyOrder(
            Set.of(0, 1, 2),
            Set.of(1, 2, 3));
    }

    @Test
    void handlesIsolatedVerticesAndIgnoresSelfLoops() {
        assertThat(new HashSet<>(BronKerbosch.findMaximalCliques(
            List.of(Set.of(0), Set.of()))))
            .containsExactlyInAnyOrder(Set.of(0), Set.of(1));
        assertThat(BronKerbosch.findMaximalCliques(List.of()))
            .containsExactly(Set.of());
    }

    @Test
    void rejectsMalformedAdjacency() {
        assertThatIllegalArgumentException().isThrownBy(() -> BronKerbosch.findMaximalCliques(null))
            .withMessage("Adjacency list must not be null");
        assertThatIllegalArgumentException().isThrownBy(
            () -> BronKerbosch.findMaximalCliques(java.util.Arrays.asList((Set<Integer>) null)))
            .withMessage("Adjacency list must not contain null sets");
        assertThatIllegalArgumentException().isThrownBy(
            () -> BronKerbosch.findMaximalCliques(List.of(Set.of(1))))
            .withMessage("Neighbor index out of bounds: 1");
    }
}
