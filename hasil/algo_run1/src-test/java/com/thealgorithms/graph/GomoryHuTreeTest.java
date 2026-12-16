package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class GomoryHuTreeTest {
    @Test
    void buildsTreeForTwoVertices() {
        int[][] tree = GomoryHuTree.buildTree(new int[][] {{0, 7}, {7, 0}});
        assertThat(tree[0]).containsExactly(-1, 0);
        assertThat(tree[1]).containsExactly(0, 7);
    }

    @Test
    void buildsTreeForWeightedTriangle() {
        int[][] tree = GomoryHuTree.buildTree(new int[][] {{0, 3, 1}, {3, 0, 2}, {1, 2, 0}});
        assertThat(tree[0]).containsExactly(-1, 0, 1);
        assertThat(tree[1]).containsExactly(0, 4, 3);
    }

    @Test
    void handlesOneVertexAndRejectsInvalidMatrices() {
        int[][] tree = GomoryHuTree.buildTree(new int[][] {{0}});
        assertThat(tree[0]).containsExactly(-1);
        assertThat(tree[1]).containsExactly(0);
        assertThatIllegalArgumentException().isThrownBy(() -> GomoryHuTree.buildTree(null));
        assertThatIllegalArgumentException().isThrownBy(() -> GomoryHuTree.buildTree(new int[][] {{0, 1}}));
        assertThatIllegalArgumentException().isThrownBy(() -> GomoryHuTree.buildTree(new int[][] {{0, -1}, {0, 0}}));
    }
}
