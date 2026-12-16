package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class AllPathsFromSourceToTargetTest {
    @Test
    void findsEverySimplePathInAdjacencyOrder() {
        AllPathsFromSourceToTarget.nm.clear();

        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(4, new int[][] {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {0, 3}}, 0, 3))
            .containsExactly(List.of(0, 1, 3), List.of(0, 2, 3), List.of(0, 3));
    }

    @Test
    void sourceEqualToDestinationProducesSingletonPath() {
        AllPathsFromSourceToTarget.nm.clear();

        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(1, new int[0][0], 0, 0)).containsExactly(List.of(0));
    }

    @Test
    void avoidsRevisitingVerticesInCycles() {
        AllPathsFromSourceToTarget.nm.clear();

        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(3, new int[][] {{0, 1}, {1, 0}, {1, 2}}, 0, 2))
            .containsExactly(List.of(0, 1, 2));
    }

    @Test
    @Tag("suspected-bug")
    void independentCallsDoNotRetainPathsFromEarlierGraphs() {
        AllPathsFromSourceToTarget.nm.clear();
        AllPathsFromSourceToTarget.allPathsFromSourceToTarget(2, new int[][] {{0, 1}}, 0, 1);

        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(2, new int[0][0], 0, 1)).isEmpty();
    }
}
