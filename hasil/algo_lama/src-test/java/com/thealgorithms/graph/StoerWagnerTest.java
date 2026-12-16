package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class StoerWagnerTest {
    @Test
    void findsExactCutsForWeightedAndDisconnectedGraphs() {
        int[][] cycle = {
            {0, 1, 0, 4},
            {1, 0, 2, 0},
            {0, 2, 0, 3},
            {4, 0, 3, 0}
        };
        assertThat(new StoerWagner().findMinCut(cycle)).isEqualTo(3);
        assertThat(new StoerWagner().findMinCut(new int[][] {{0, 5}, {5, 0}})).isEqualTo(5);
        assertThat(new StoerWagner().findMinCut(new int[][] {{0, 0}, {0, 0}})).isZero();
        assertThat(new StoerWagner().findMinCut(new int[][] {{0}})).isZero();
        assertThat(new StoerWagner().findMinCut(new int[0][0])).isZero();
    }

    @Test
    void agreesWithExhaustiveCutsOnSeededSmallUndirectedGraphs() {
        Random random = new Random(42631);
        for (int sample = 0; sample < 35; sample++) {
            int n = 2 + random.nextInt(6);
            int[][] graph = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    graph[i][j] = random.nextInt(8);
                    graph[j][i] = graph[i][j];
                }
            }
            assertThat(new StoerWagner().findMinCut(graph))
                .as("sample %s", sample)
                .isEqualTo(bruteCut(graph));
        }
    }

    private static int bruteCut(int[][] graph) {
        int n = graph.length;
        int minimum = Integer.MAX_VALUE;
        for (int mask = 1; mask < (1 << n) - 1; mask++) {
            if ((mask & 1) == 0) {
                continue;
            }
            int cut = 0;
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (((mask >>> u) & 1) != ((mask >>> v) & 1)) {
                        cut += graph[u][v];
                    }
                }
            }
            minimum = Math.min(minimum, cut / 2);
        }
        return minimum;
    }
}
