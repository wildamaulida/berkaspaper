package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class DinicTest {
    @Test
    void computesCanonicalMaximumFlowWithoutMutatingCapacities() {
        int[][] capacity = {
            {0, 16, 13, 0, 0, 0},
            {0, 0, 10, 12, 0, 0},
            {0, 4, 0, 0, 14, 0},
            {0, 0, 9, 0, 0, 20},
            {0, 0, 0, 7, 0, 4},
            {0, 0, 0, 0, 0, 0}
        };
        int[][] original = copy(capacity);

        assertThat(Dinic.maxFlow(capacity, 0, 5)).isEqualTo(23);
        assertThat(java.util.Arrays.deepEquals(capacity, original)).isTrue();
        assertThat(Dinic.maxFlow(new int[][] {{0, 7}, {0, 0}}, 0, 1)).isEqualTo(7);
        assertThat(Dinic.maxFlow(new int[][] {{5}}, 0, 0)).isZero();
    }

    @Test
    void agreesWithEdmondsKarpOnSeededDirectedNetworks() {
        Random random = new Random(71031);
        for (int sample = 0; sample < 40; sample++) {
            int n = 2 + random.nextInt(6);
            int[][] capacity = new int[n][n];
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (u != v) {
                        capacity[u][v] = random.nextInt(8);
                    }
                }
            }
            assertThat(Dinic.maxFlow(capacity, 0, n - 1))
                .as("sample %s", sample)
                .isEqualTo(EdmondsKarp.maxFlow(capacity, 0, n - 1));
        }
    }

    @Test
    void validatesMatrixCapacitiesAndEndpoints() {
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(null, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(new int[][] {{0, 1}}, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(new int[][] {{-1}}, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> Dinic.maxFlow(new int[][] {{0}}, -1, 0));
    }

    private static int[][] copy(int[][] matrix) {
        return java.util.Arrays.stream(matrix).map(int[]::clone).toArray(int[][]::new);
    }
}
