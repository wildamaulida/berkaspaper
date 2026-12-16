package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class GomoryHuTreeBehaviorTest {

    @Test
    void buildsTreeWithExpectedPairwiseCutWeights() {
        int[][] singleton = GomoryHuTree.buildTree(new int[][] {{0}});
        assertThat(singleton[0]).containsExactly(-1);
        assertThat(singleton[1]).containsExactly(0);

        int[][] pair = GomoryHuTree.buildTree(new int[][] {{0, 4}, {4, 0}});
        assertThat(pair[0]).containsExactly(-1, 0);
        assertThat(pair[1]).containsExactly(0, 4);

        int[][] path = {{0, 5, 0}, {5, 0, 2}, {0, 2, 0}};
        int[][] tree = GomoryHuTree.buildTree(path);
        assertThat(tree[0]).containsExactly(-1, 0, 1);
        assertThat(tree[1]).containsExactly(0, 5, 2);
    }

    @Test
    void acceptsDisconnectedGraphAndRejectsInvalidMatrices() {
        int[][] tree = GomoryHuTree.buildTree(new int[][] {{0, 0}, {0, 0}});
        assertThat(tree[0]).containsExactly(-1, 0);
        assertThat(tree[1]).containsExactly(0, 0);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(new int[0][0])).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(new int[][] {{0, 1}}))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> GomoryHuTree.buildTree(new int[][] {{0, -1}, {-1, 0}}))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
