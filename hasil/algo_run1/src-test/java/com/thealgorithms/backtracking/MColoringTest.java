package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class MColoringTest {
    @Test
    void colorsAPathAndDisconnectedVerticesWithOneColor() {
        ArrayList<Node> path = graph(3);
        connect(path, 1, 2);
        connect(path, 2, 3);

        assertThat(MColoring.isColoringPossible(path, 3, 2)).isTrue();
        assertThat(path.get(1).color).isNotEqualTo(path.get(2).color);
        assertThat(path.get(2).color).isNotEqualTo(path.get(3).color);
        assertThat(MColoring.isColoringPossible(graph(2), 2, 1)).isTrue();
    }

    @Test
    void rejectsColorLimitsTooSmallForEdgesAndOddCycles() {
        ArrayList<Node> edge = graph(2);
        connect(edge, 1, 2);
        assertThat(MColoring.isColoringPossible(edge, 2, 0)).isFalse();

        ArrayList<Node> triangle = graph(3);
        connect(triangle, 1, 2);
        connect(triangle, 2, 3);
        connect(triangle, 3, 1);
        assertThat(MColoring.isColoringPossible(triangle, 3, 2)).isFalse();
        assertThat(MColoring.isColoringPossible(graph(0), 0, 1)).isTrue();
    }

    private static ArrayList<Node> graph(int vertexCount) {
        ArrayList<Node> nodes = new ArrayList<>();
        for (int i = 0; i <= vertexCount; i++) {
            nodes.add(new Node());
        }
        return nodes;
    }

    private static void connect(ArrayList<Node> nodes, int first, int second) {
        nodes.get(first).edges.add(second);
        nodes.get(second).edges.add(first);
    }
}
