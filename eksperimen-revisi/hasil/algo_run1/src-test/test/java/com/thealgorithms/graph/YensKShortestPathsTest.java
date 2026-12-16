package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;

class YensKShortestPathsTest {
    @Test
    void returnsLooplessPathsOrderedByTotalCost() {
        int[][] weights = {
            {-1, 1, 1, 3},
            {-1, -1, -1, 1},
            {-1, -1, -1, 1},
            {-1, -1, -1, -1}
        };
        assertThat(YensKShortestPaths.kShortestPaths(weights, 0, 3, 5))
            .containsExactly(List.of(0, 1, 3), List.of(0, 2, 3), List.of(0, 3));
        assertThat(weights[0]).containsExactly(-1, 1, 1, 3);
    }

    @Test
    void handlesNoPathZeroWeightEdgesAndSameEndpoint() {
        assertThat(YensKShortestPaths.kShortestPaths(new int[][] {{-1, -1}, {-1, -1}}, 0, 1, 3)).isEmpty();
        assertThat(YensKShortestPaths.kShortestPaths(new int[][] {{-1, 0}, {-1, -1}}, 0, 1, 1))
            .containsExactly(List.of(0, 1));
        assertThat(YensKShortestPaths.kShortestPaths(new int[][] {{-1}}, 0, 0, 2))
            .containsExactly(List.of(0));
    }

    @Test
    void validatesMatrixIndicesWeightsAndK() {
        assertThatIllegalArgumentException().isThrownBy(() -> YensKShortestPaths.kShortestPaths(null, 0, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-1, 0}}, 0, 1, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-2}}, 0, 0, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> YensKShortestPaths.kShortestPaths(new int[][] {{-1}}, 0, 0, 0));
    }
}
