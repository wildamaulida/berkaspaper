package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class HungarianAlgorithmTest {
    @Test
    void minimizesSquareAndRectangularAssignments() {
        HungarianAlgorithm.Result square = HungarianAlgorithm.solve(new int[][] {
            {4, 1, 3}, {2, 0, 5}, {3, 2, 2}
        });
        assertThat(square.minCost).isEqualTo(5);
        assertThat(square.assignment).containsExactly(1, 0, 2);

        HungarianAlgorithm.Result moreWorkers = HungarianAlgorithm.solve(new int[][] {{8, 2, 4}, {3, 7, 5}});
        assertThat(moreWorkers.minCost).isEqualTo(5);
        assertThat(moreWorkers.assignment).containsExactly(1, 0);

        HungarianAlgorithm.Result moreTasks = HungarianAlgorithm.solve(new int[][] {{1}, {4}});
        assertThat(moreTasks.minCost).isEqualTo(1);
        assertThat(moreTasks.assignment).containsExactly(0, -1);
    }

    @Test
    void validatesMatrixShapeAndCosts() {
        assertThatThrownBy(() -> HungarianAlgorithm.solve(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[0][0])).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{}})).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{1}, {1, 2}})).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{-1}})).isInstanceOf(IllegalArgumentException.class);
    }
}
