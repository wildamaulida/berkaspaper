package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AllPathsFromSourceToTargetTests {
    @BeforeEach
    void clearSharedResults() {
        AllPathsFromSourceToTarget.nm.clear();
    }

    @Test
    void returnsEverySimplePathWithoutFollowingCycles() {
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {1, 3}, {2, 1}, {2, 3}, {3, 0}};

        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(4, edges, 0, 3))
            .containsExactly(List.of(0, 1, 2, 3), List.of(0, 1, 3), List.of(0, 2, 1, 3), List.of(0, 2, 3));
    }

    @Test
    void sourceEqualToDestinationProducesTheSingleVertexPath() {
        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(1, new int[0][0], 0, 0))
            .containsExactly(List.of(0));
    }
}
