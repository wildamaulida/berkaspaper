package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class HungarianAlgorithmTest {
    @Test
    void findsMinimumCostSquareAssignment() {
        HungarianAlgorithm.Result result = HungarianAlgorithm.solve(new int[][] {{4, 1, 3}, {2, 0, 5}, {3, 2, 2}});
        assertThat(result.minCost).isEqualTo(5);
        assertThat(result.assignment).containsExactly(1, 0, 2);
    }

    @Test
    void handlesBothRectangularOrientations() {
        HungarianAlgorithm.Result fewerWorkers = HungarianAlgorithm.solve(new int[][] {{1, 4}, {2, 3}, {5, 0}});
        assertThat(fewerWorkers.minCost).isEqualTo(1);
        assertThat(fewerWorkers.assignment).containsExactly(0, -1, 1);

        HungarianAlgorithm.Result fewerTasks = HungarianAlgorithm.solve(new int[][] {{5, 1, 4}, {2, 3, 0}});
        assertThat(fewerTasks.minCost).isEqualTo(1);
        assertThat(fewerTasks.assignment).containsExactly(1, 2);
    }

    @Test
    void rejectsEmptyRaggedAndNegativeCosts() {
        assertThatIllegalArgumentException().isThrownBy(() -> HungarianAlgorithm.solve(null));
        assertThatIllegalArgumentException().isThrownBy(() -> HungarianAlgorithm.solve(new int[0][0]));
        assertThatIllegalArgumentException().isThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{}}));
        assertThatIllegalArgumentException().isThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{1}, {2, 3}}));
        assertThatIllegalArgumentException().isThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{-1}}));
    }
}
