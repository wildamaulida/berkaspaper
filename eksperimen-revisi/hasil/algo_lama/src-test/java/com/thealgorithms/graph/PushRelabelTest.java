package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class PushRelabelTest {
    @Test
    void computesCanonicalFlowAndHandlesZeroFlowAndSameSourceSink() {
        int[][] capacity = {
            {0, 16, 13, 0, 0, 0},
            {0, 0, 10, 12, 0, 0},
            {0, 4, 0, 0, 14, 0},
            {0, 0, 9, 0, 0, 20},
            {0, 0, 0, 7, 0, 4},
            {0, 0, 0, 0, 0, 0}
        };
        assertThat(PushRelabel.maxFlow(capacity, 0, 5)).isEqualTo(23);
        assertThat(PushRelabel.maxFlow(new int[][] {{0, 0}, {0, 0}}, 0, 1)).isZero();
        assertThat(PushRelabel.maxFlow(new int[][] {{3}}, 0, 0)).isZero();
    }

    @Test
    void agreesWithEdmondsKarpOnSeededSmallNetworks() {
        Random random = new Random(7033);
        for (int sample = 0; sample < 35; sample++) {
            int n = 2 + random.nextInt(6);
            int[][] capacity = new int[n][n];
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (u != v) {
                        capacity[u][v] = random.nextInt(7);
                    }
                }
            }
            assertThat(PushRelabel.maxFlow(capacity, 0, n - 1))
                .as("sample %s", sample)
                .isEqualTo(EdmondsKarp.maxFlow(capacity, 0, n - 1));
        }
    }

    @Test
    void validatesCapacityAndIndices() {
        assertThatIllegalArgumentException().isThrownBy(() -> PushRelabel.maxFlow(null, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(
            () -> PushRelabel.maxFlow(new int[][] {{0}, {0}}, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(
            () -> PushRelabel.maxFlow(new int[][] {{-1}}, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(
            () -> PushRelabel.maxFlow(new int[][] {{0}}, 0, 1));
    }
}
