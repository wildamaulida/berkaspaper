package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class GomoryHuTreeTest {
    @Test
    void buildsTreeWithExpectedPairwiseCutValues() {
        int[][] capacity = {
            {0, 3, 2}, {3, 0, 1}, {2, 1, 0}
        };
        int[][] tree = GomoryHuTree.buildTree(capacity);
        assertThat(tree.length).isEqualTo(2);
        assertThat(tree[0]).containsExactly(-1, 0, 0);
        assertThat(tree[1]).containsExactly(0, 4, 3);
        assertThat(capacity[0]).containsExactly(0, 3, 2);
        assertThat(capacity[1]).containsExactly(3, 0, 1);
        assertThat(capacity[2]).containsExactly(2, 1, 0);
    }

    @Test
    void handlesSingletonAndRejectsInvalidMatrices() {
        int[][] singleton = GomoryHuTree.buildTree(new int[][] {{0}});
        assertThat(singleton[0]).containsExactly(-1);
        assertThat(singleton[1]).containsExactly(0);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(new int[0][0])).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(new int[][] {{0, 1}})).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(new int[][] {{0, -1}, {1, 0}}))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
