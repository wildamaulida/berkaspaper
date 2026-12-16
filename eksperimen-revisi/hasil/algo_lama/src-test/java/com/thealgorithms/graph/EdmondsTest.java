package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class EdmondsTest {
    @Test
    void findsMinimumArborescenceAndContractsASelectedCycle() {
        List<Edmonds.Edge> edges = List.of(
            new Edmonds.Edge(0, 1, 5),
            new Edmonds.Edge(0, 2, 5),
            new Edmonds.Edge(1, 2, 1),
            new Edmonds.Edge(2, 1, 1),
            new Edmonds.Edge(1, 3, 2),
            new Edmonds.Edge(2, 3, 4));

        assertThat(Edmonds.findMinimumSpanningArborescence(4, edges, 0)).isEqualTo(8);
    }

    @Test
    void acceptsNegativeWeightsAndReportsUnreachableNodes() {
        assertThat(Edmonds.findMinimumSpanningArborescence(
            3,
            List.of(new Edmonds.Edge(0, 1, -3), new Edmonds.Edge(1, 2, 0)),
            0)).isEqualTo(-3);
        assertThat(Edmonds.findMinimumSpanningArborescence(
            3, List.of(new Edmonds.Edge(0, 1, 1)), 0)).isEqualTo(-1);
        assertThat(Edmonds.findMinimumSpanningArborescence(1, List.of(), 0)).isZero();
    }

    @Test
    void rejectsInvalidRoot() {
        assertThatIllegalArgumentException().isThrownBy(
            () -> Edmonds.findMinimumSpanningArborescence(2, List.of(), 2))
            .withMessage("Invalid number of vertices or root");
    }
}
