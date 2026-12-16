package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class YensKShortestPathsTest {
    @Test
    void returnsLooplessPathsInIncreasingCostOrderWithoutMutatingMatrix() {
        int[][] weights = {
            {-1, 1, 2, -1}, {-1, -1, 1, 4}, {-1, -1, -1, 1}, {-1, -1, -1, -1}
        };
        int[][] original = {
            {-1, 1, 2, -1}, {-1, -1, 1, 4}, {-1, -1, -1, 1}, {-1, -1, -1, -1}
        };
        assertThat(YensKShortestPaths.kShortestPaths(weights, 0, 3, 3))
            .containsExactly(List.of(0, 2, 3), List.of(0, 1, 2, 3), List.of(0, 1, 3));
        for (int i = 0; i < weights.length; i++) {
            assertThat(weights[i]).containsExactly(original[i]);
        }
        assertThat(YensKShortestPaths.kShortestPaths(weights, 3, 0, 2)).isEmpty();
        assertThat(YensKShortestPaths.kShortestPaths(weights, 2, 2, 2)).containsExactly(List.of(2));
    }

    @Test
    void validatesInputAndSupportsZeroWeightEdge() {
        assertThat(YensKShortestPaths.kShortestPaths(new int[][] {{-1, 0}, {-1, -1}}, 0, 1, 1))
            .containsExactly(List.of(0, 1));
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(null, 0, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-1, 1}}, 0, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-2}}, 0, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-1}}, -1, 0, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-1}}, 0, 0, 0))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
