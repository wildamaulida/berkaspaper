package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class GomoryHuTreeTest {
    @Test
    void buildsTreeWhosePathBottlenecksEqualAllPairMinimumCuts() {
        int[][] capacity = {
            {0, 3, 1, 0},
            {3, 0, 2, 1},
            {1, 2, 0, 4},
            {0, 1, 4, 0}
        };
        int[][] tree = GomoryHuTree.buildTree(capacity);

        assertThat(tree).hasNumberOfRows(2);
        assertThat(tree[0]).hasSize(4);
        assertThat(tree[1][0]).isZero();
        for (int s = 0; s < capacity.length; s++) {
            for (int t = s + 1; t < capacity.length; t++) {
                assertThat(pathMinimum(tree[0], tree[1], s, t))
                    .as("min cut between %s and %s", s, t)
                    .isEqualTo(EdmondsKarp.maxFlow(capacity, s, t));
            }
        }
    }

    @Test
    void handlesSingletonAndDisconnectedGraphs() {
        assertThat(java.util.Arrays.deepEquals(
            GomoryHuTree.buildTree(new int[][] {{0}}),
            new int[][] {{-1}, {0}})).isTrue();
        int[][] disconnected = GomoryHuTree.buildTree(new int[][] {{0, 0}, {0, 0}});
        assertThat(disconnected[0]).containsExactly(-1, 0);
        assertThat(disconnected[1]).containsExactly(0, 0);
    }

    @Test
    void rejectsInvalidCapacityMatrices() {
        assertThatIllegalArgumentException().isThrownBy(() -> GomoryHuTree.buildTree(null));
        assertThatIllegalArgumentException().isThrownBy(
            () -> GomoryHuTree.buildTree(new int[][] {{0, 1}}));
        assertThatIllegalArgumentException().isThrownBy(
            () -> GomoryHuTree.buildTree(new int[][] {{-1}}));
    }

    private static int pathMinimum(int[] parent, int[] weight, int source, int target) {
        boolean[] ancestors = new boolean[parent.length];
        int[] minimumToAncestor = new int[parent.length];
        int node = source;
        int minimum = Integer.MAX_VALUE;
        while (node != -1) {
            ancestors[node] = true;
            minimumToAncestor[node] = minimum;
            if (parent[node] != -1) {
                minimum = Math.min(minimum, weight[node]);
            }
            node = parent[node];
        }
        node = target;
        minimum = Integer.MAX_VALUE;
        while (!ancestors[node]) {
            minimum = Math.min(minimum, weight[node]);
            node = parent[node];
        }
        return Math.min(minimum, minimumToAncestor[node]);
    }
}
