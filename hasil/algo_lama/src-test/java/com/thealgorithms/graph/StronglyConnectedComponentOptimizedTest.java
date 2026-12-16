package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class StronglyConnectedComponentOptimizedTest {
    @Test
    void countsCanonicalComponentsAndEmptyGraph() {
        HashMap<Integer, List<Integer>> adjacency = new HashMap<>();
        adjacency.put(0, List.of(1));
        adjacency.put(1, List.of(2, 4, 5));
        adjacency.put(2, List.of(3, 6));
        adjacency.put(3, List.of(2, 7));
        adjacency.put(4, List.of(0, 5));
        adjacency.put(5, List.of(6));
        adjacency.put(6, List.of(5));
        adjacency.put(7, List.of(3, 6));

        assertThat(new StronglyConnectedComponentOptimized().getOutput(adjacency, 8)).isEqualTo(3);
        assertThat(new StronglyConnectedComponentOptimized().getOutput(new HashMap<>(), 0)).isZero();
    }

    @Test
    void handlesIsolatedVerticesAndMatchesReachabilityReference() {
        assertThat(new StronglyConnectedComponentOptimized().getOutput(new HashMap<>(), 3))
            .isEqualTo(3);
        Random random = new Random(1199);
        for (int sample = 0; sample < 25; sample++) {
            int n = 1 + random.nextInt(7);
            HashMap<Integer, List<Integer>> adjacency = new HashMap<>();
            for (int u = 0; u < n; u++) {
                List<Integer> neighbors = new ArrayList<>();
                for (int v = 0; v < n; v++) {
                    if (random.nextInt(4) == 0) {
                        neighbors.add(v);
                    }
                }
                adjacency.put(u, neighbors);
            }
            assertThat(new StronglyConnectedComponentOptimized().getOutput(adjacency, n))
                .as("sample %s", sample)
                .isEqualTo(countByMutualReachability(adjacency, n));
        }
    }

    @Test
    void exposesDepthFirstHelperContracts() {
        StronglyConnectedComponentOptimized algorithm = new StronglyConnectedComponentOptimized();
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, List.of(1));
        graph.put(1, List.of());
        int[] visited = {-1, -1};
        Stack<Integer> finishingOrder = new Stack<>();
        algorithm.btrack(graph, visited, finishingOrder, 0);
        assertThat(visited).containsExactly(1, 1);
        assertThat(finishingOrder).containsExactly(1, 0);
        int[] reverseVisited = {-1, -1};
        List<Integer> component = new ArrayList<>();
        algorithm.btrack2(graph, reverseVisited, 1, component);
        assertThat(component).containsExactly(1);
    }

    private static int countByMutualReachability(HashMap<Integer, List<Integer>> graph, int n) {
        boolean[][] reachable = new boolean[n][n];
        for (int source = 0; source < n; source++) {
            Queue<Integer> queue = new ArrayDeque<>();
            reachable[source][source] = true;
            queue.add(source);
            while (!queue.isEmpty()) {
                int u = queue.remove();
                for (int v : graph.get(u)) {
                    if (!reachable[source][v]) {
                        reachable[source][v] = true;
                        queue.add(v);
                    }
                }
            }
        }
        boolean[] grouped = new boolean[n];
        int components = 0;
        for (int u = 0; u < n; u++) {
            if (!grouped[u]) {
                components++;
                for (int v = 0; v < n; v++) {
                    if (reachable[u][v] && reachable[v][u]) {
                        grouped[v] = true;
                    }
                }
            }
        }
        return components;
    }
}
