package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class MColoringTests {
    @Test
    void colorsAConnectedEdgeWithTwoColors() {
        ArrayList<Node> nodes = nodes(2);
        connect(nodes, 1, 2);

        assertThat(MColoring.isColoringPossible(nodes, 2, 2)).isTrue();
        assertThat(nodes.get(1).color).isNotEqualTo(nodes.get(2).color);
    }

    @Test
    void enforcesColorLimitAndProcessesDisconnectedComponents() {
        ArrayList<Node> edge = nodes(2);
        connect(edge, 1, 2);
        assertThat(MColoring.isColoringPossible(edge, 2, 1)).isFalse();

        ArrayList<Node> disconnected = nodes(3);
        connect(disconnected, 1, 2);
        assertThat(MColoring.isColoringPossible(disconnected, 3, 2)).isTrue();
    }

    private static ArrayList<Node> nodes(int count) {
        ArrayList<Node> result = new ArrayList<>();
        result.add(new Node());
        for (int i = 0; i < count; i++) {
            result.add(new Node());
        }
        return result;
    }

    private static void connect(ArrayList<Node> nodes, int first, int second) {
        nodes.get(first).edges.add(second);
        nodes.get(second).edges.add(first);
    }
}
