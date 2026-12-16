package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class AllPathsFromSourceToTargetTest {
    @BeforeEach
    void clearSharedResults() {
        AllPathsFromSourceToTarget.nm.clear();
    }

    @Test
    void returnsEverySimplePathWithoutFollowingCycles() {
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {1, 3}, {2, 1}, {2, 3}};

        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(4, edges, 0, 3))
            .containsExactly(List.of(0, 1, 2, 3), List.of(0, 1, 3), List.of(0, 2, 1, 3), List.of(0, 2, 3));
    }

    @Test
    void returnsTheSingleVertexPathAndAnEmptyResultWhenUnreachable() {
        AllPathsFromSourceToTarget graph = new AllPathsFromSourceToTarget(3);

        graph.storeAllPaths(1, 1);
        assertThat(AllPathsFromSourceToTarget.nm).containsExactly(List.of(1));

        AllPathsFromSourceToTarget.nm.clear();
        graph.storeAllPaths(0, 2);
        assertThat(AllPathsFromSourceToTarget.nm).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void separateDriverCallsShouldNotSharePaths() {
        AllPathsFromSourceToTarget.allPathsFromSourceToTarget(2, new int[][] {{0, 1}}, 0, 1);

        List<List<Integer>> secondResult = AllPathsFromSourceToTarget.allPathsFromSourceToTarget(2, new int[0][2], 0, 1);

        assertThat(secondResult).isEmpty();
    }
}
