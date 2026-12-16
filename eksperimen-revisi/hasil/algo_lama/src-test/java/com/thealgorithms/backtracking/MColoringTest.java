package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class MColoringTest {
    @Test
    void colorsAPathWithTwoColorsAndRejectsAnOddCycleWithTwo() {
        ArrayList<Node> path = graph(3, new int[][] {{1, 2}, {2, 3}});
        assertThat(MColoring.isColoringPossible(path, 3, 2)).isTrue();

        ArrayList<Node> triangle = graph(3, new int[][] {{1, 2}, {2, 3}, {1, 3}});
        assertThat(MColoring.isColoringPossible(triangle, 3, 2)).isFalse();
    }

    @Test
    void supportsDisconnectedGraphsAndSingleVertices() {
        assertThat(MColoring.isColoringPossible(graph(4, new int[][] {{1, 2}}), 4, 1)).isFalse();
        assertThat(MColoring.isColoringPossible(graph(1, new int[0][0]), 1, 1)).isTrue();
        assertThat(MColoring.isColoringPossible(graph(3, new int[][] {{1, 2}, {2, 3}}), 3, 3)).isTrue();
    }

    private static ArrayList<Node> graph(int vertices, int[][] edges) {
        ArrayList<Node> nodes = new ArrayList<>();
        for (int i = 0; i <= vertices; i++) {
            nodes.add(new Node());
        }
        for (int[] edge : edges) {
            nodes.get(edge[0]).edges.add(edge[1]);
            nodes.get(edge[1]).edges.add(edge[0]);
        }
        return nodes;
    }
}
