package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class AllPathsFromSourceToTargetTest {
    @BeforeEach
    void clearSharedResults() {
        AllPathsFromSourceToTarget.nm.clear();
    }

    @Test
    @Timeout(2)
    void findsEverySimplePathExactlyOnce() {
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {1, 3}, {2, 3}};

        List<List<Integer>> paths = AllPathsFromSourceToTarget.allPathsFromSourceToTarget(4, edges, 0, 3);

        assertThat(paths).hasSize(3);
        assertThat(new HashSet<>(paths)).hasSameSizeAs(paths);
        assertThat(paths).allSatisfy(path -> {
            assertThat(path.get(0)).isZero();
            assertThat(path.get(path.size() - 1)).isEqualTo(3);
            assertThat(new HashSet<>(path)).hasSameSizeAs(path);
            for (int i = 1; i < path.size(); i++) {
                int from = path.get(i - 1);
                int to = path.get(i);
                assertThat(hasEdge(edges, from, to)).isTrue();
            }
        });
    }

    @Test
    @Timeout(2)
    void returnsSingletonWhenSourceIsDestinationAndEmptyWhenUnreachable() {
        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(2, new int[0][0], 1, 1))
            .containsExactly(List.of(1));
        AllPathsFromSourceToTarget.nm.clear();
        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(2, new int[0][0], 0, 1)).isEmpty();
    }

    @Test
    @Timeout(2)
    @Tag("suspected-bug")
    void doesNotLeakPathsBetweenIndependentCalls() {
        AllPathsFromSourceToTarget.allPathsFromSourceToTarget(2, new int[][] {{0, 1}}, 0, 1);
        assertThat(AllPathsFromSourceToTarget.allPathsFromSourceToTarget(3, new int[][] {{0, 2}}, 0, 2))
            .containsExactly(List.of(0, 2));
    }

    private static boolean hasEdge(int[][] edges, int from, int to) {
        for (int[] edge : edges) {
            if (edge[0] == from && edge[1] == to) {
                return true;
            }
        }
        return false;
    }
}
