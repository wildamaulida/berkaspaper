package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class ZeroOneBfsTest {
    @Test
    void computesDistancesAcrossZeroAndOneWeightsAndUnreachableNodes() {
        List<List<int[]>> adjacency = adjacency(5);
        edge(adjacency, 0, 1, 1);
        edge(adjacency, 0, 2, 0);
        edge(adjacency, 2, 1, 0);
        edge(adjacency, 1, 3, 1);

        assertThat(ZeroOneBfs.shortestPaths(5, adjacency, 0))
            .containsExactly(0, 0, 0, 1, Integer.MAX_VALUE);
    }

    @Test
    void parallelEdgesUseTheLowerWeightForTheShortestRoute() {
        List<List<int[]>> adjacency = adjacency(2);
        edge(adjacency, 0, 1, 1);
        edge(adjacency, 0, 1, 0);

        assertThat(ZeroOneBfs.shortestPaths(2, adjacency, 0)).containsExactly(0, 0);
    }

    @Test
    void skipsMalformedAndOutOfRangeEdgesButRejectsOtherWeights() {
        List<List<int[]>> adjacency = adjacency(2);
        adjacency.get(0).add(null);
        adjacency.get(0).add(new int[] {1});
        adjacency.get(0).add(new int[] {4, 0});
        assertThat(ZeroOneBfs.shortestPaths(2, adjacency, 0))
            .containsExactly(0, Integer.MAX_VALUE);
        adjacency.get(0).add(new int[] {1, 2});
        assertThatIllegalArgumentException().isThrownBy(
            () -> ZeroOneBfs.shortestPaths(2, adjacency, 0))
            .withMessage("Edge weight must be 0 or 1");
        assertThatIllegalArgumentException().isThrownBy(
            () -> ZeroOneBfs.shortestPaths(0, List.of(), 0));
    }

    @Test
    void agreesWithFloydWarshallOnSeededZeroOneGraphs() {
        Random random = new Random(1928);
        for (int sample = 0; sample < 30; sample++) {
            int n = 1 + random.nextInt(8);
            List<List<int[]>> adjacency = adjacency(n);
            int[][] distances = new int[n][n];
            for (int[] row : distances) {
                Arrays.fill(row, 1000);
            }
            for (int u = 0; u < n; u++) {
                distances[u][u] = 0;
                for (int v = 0; v < n; v++) {
                    if (u != v && random.nextBoolean()) {
                        int weight = random.nextInt(2);
                        edge(adjacency, u, v, weight);
                        distances[u][v] = weight;
                    }
                }
            }
            for (int k = 0; k < n; k++) {
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        distances[i][j] = Math.min(
                            distances[i][j], distances[i][k] + distances[k][j]);
                    }
                }
            }
            int source = random.nextInt(n);
            int[] expected = distances[source].clone();
            for (int v = 0; v < n; v++) {
                if (expected[v] >= 1000) {
                    expected[v] = Integer.MAX_VALUE;
                }
            }
            assertThat(ZeroOneBfs.shortestPaths(n, adjacency, source))
                .as("sample %s", sample)
                .containsExactly(expected);
        }
    }

    private static List<List<int[]>> adjacency(int n) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        return graph;
    }

    private static void edge(List<List<int[]>> graph, int from, int to, int weight) {
        graph.get(from).add(new int[] {to, weight});
    }
}
