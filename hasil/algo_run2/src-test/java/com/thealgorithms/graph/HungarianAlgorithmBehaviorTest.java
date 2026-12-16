package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class HungarianAlgorithmBehaviorTest {

    @Test
    void findsMinimumCostSquareAndRectangularAssignments() {
        HungarianAlgorithm.Result square =
            HungarianAlgorithm.solve(new int[][] {{4, 1, 3}, {2, 0, 5}, {3, 2, 2}});
        assertThat(square.assignment).containsExactly(1, 0, 2);
        assertThat(square.minCost).isEqualTo(5);

        HungarianAlgorithm.Result wide = HungarianAlgorithm.solve(new int[][] {{5, 1, 3}, {2, 4, 6}});
        assertThat(wide.assignment).containsExactly(1, 0);
        assertThat(wide.minCost).isEqualTo(3);

        HungarianAlgorithm.Result tall = HungarianAlgorithm.solve(new int[][] {{1}, {2}});
        assertThat(tall.minCost).isEqualTo(1);
        assertThat(tall.assignment).containsExactly(0, -1);
    }

    @Test
    void validatesMatrixShapeAndCosts() {
        assertThatThrownBy(() -> HungarianAlgorithm.solve(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[0][0])).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{}})).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{1}, {1, 2}}))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{-1}}))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
