package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MColoringTest {
    @Test
    void colorsAPathWithTwoColors() {
        ArrayList<Node> nodes = nodes(2);
        connect(nodes, 1, 2);

        assertThat(MColoring.isColoringPossible(nodes, 2, 2)).isTrue();
    }

    @Test
    void colorsDisconnectedComponentsIndependently() {
        ArrayList<Node> nodes = nodes(3);
        connect(nodes, 1, 2);

        assertThat(MColoring.isColoringPossible(nodes, 3, 2)).isTrue();
    }

    @Test
    void allowsAnEmptyGraphWithZeroColors() {
        assertThat(MColoring.isColoringPossible(new ArrayList<>(), 0, 0)).isTrue();
    }

    @Test
    @Tag("suspected-bug")
    void rejectsANonEmptyGraphWhenNoColorsAreAllowed() {
        assertThat(MColoring.isColoringPossible(nodes(1), 1, 0)).isFalse();
    }

    private static ArrayList<Node> nodes(int count) {
        ArrayList<Node> nodes = new ArrayList<>();
        for (int i = 0; i <= count; i++) {
            nodes.add(new Node());
        }
        return nodes;
    }

    private static void connect(ArrayList<Node> nodes, int first, int second) {
        nodes.get(first).edges.add(second);
        nodes.get(second).edges.add(first);
    }
}
