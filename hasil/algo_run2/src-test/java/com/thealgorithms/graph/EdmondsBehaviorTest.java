package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class EdmondsBehaviorTest {

    @Test
    void findsArborescenceCostWithAndWithoutContractedCycle() {
        assertThat(Edmonds.findMinimumSpanningArborescence(1, List.of(), 0)).isZero();
        assertThat(
                Edmonds.findMinimumSpanningArborescence(
                    4,
                    List.of(
                        new Edmonds.Edge(0, 1, 1),
                        new Edmonds.Edge(0, 2, 5),
                        new Edmonds.Edge(1, 2, 1),
                        new Edmonds.Edge(1, 3, 4),
                        new Edmonds.Edge(2, 3, 1)),
                    0))
            .isEqualTo(3);

        assertThat(
                Edmonds.findMinimumSpanningArborescence(
                    3,
                    List.of(
                        new Edmonds.Edge(0, 1, 5),
                        new Edmonds.Edge(0, 2, 5),
                        new Edmonds.Edge(1, 2, 1),
                        new Edmonds.Edge(2, 1, 1)),
                    0))
            .isEqualTo(6);
    }

    @Test
    void reportsUnreachableVerticesAndRejectsInvalidRoot() {
        assertThat(Edmonds.findMinimumSpanningArborescence(3, List.of(new Edmonds.Edge(0, 1, 2)), 0))
            .isEqualTo(-1);
        assertThatThrownBy(() -> Edmonds.findMinimumSpanningArborescence(2, List.of(), 2))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
