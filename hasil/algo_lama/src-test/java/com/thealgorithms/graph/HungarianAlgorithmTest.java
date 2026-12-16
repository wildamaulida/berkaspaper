package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class HungarianAlgorithmTest {
    @Test
    void solvesCanonicalAndRectangularAssignmentProblems() {
        HungarianAlgorithm.Result result = HungarianAlgorithm.solve(
            new int[][] {{4, 1, 3}, {2, 0, 5}, {3, 2, 2}});
        assertThat(result.minCost).isEqualTo(5);
        assertThat(result.assignment).containsExactly(1, 0, 2);

        HungarianAlgorithm.Result wide = HungarianAlgorithm.solve(new int[][] {{8, 2, 4}, {3, 7, 5}});
        assertThat(wide.minCost).isEqualTo(5);
        assertThat(wide.assignment).containsExactly(1, 0);
        HungarianAlgorithm.Result tall = HungarianAlgorithm.solve(new int[][] {{4, 8}, {2, 6}, {1, 9}});
        assertThat(tall.minCost).isEqualTo(7);
        assertThat(tall.assignment).containsExactly(-1, 1, 0);
    }

    @Test
    void matchesPermutationReferenceOnSeededSquareMatrices() {
        Random random = new Random(6091);
        for (int sample = 0; sample < 25; sample++) {
            int n = 1 + random.nextInt(5);
            int[][] costs = new int[n][n];
            for (int[] row : costs) {
                for (int j = 0; j < n; j++) {
                    row[j] = random.nextInt(20);
                }
            }
            assertThat(HungarianAlgorithm.solve(costs).minCost)
                .as("sample %s", sample)
                .isEqualTo(bruteCost(costs, 0, 0, 0));
        }
    }

    @Test
    void acceptsZeroCostsAndRejectsInvalidMatrices() {
        assertThat(HungarianAlgorithm.solve(new int[][] {{0, 0}, {0, 0}}).minCost).isZero();
        assertThatIllegalArgumentException().isThrownBy(() -> HungarianAlgorithm.solve(null));
        assertThatIllegalArgumentException().isThrownBy(() -> HungarianAlgorithm.solve(new int[][] {{}}));
        assertThatIllegalArgumentException().isThrownBy(
            () -> HungarianAlgorithm.solve(new int[][] {{1}, {1, 2}}));
        assertThatIllegalArgumentException().isThrownBy(
            () -> HungarianAlgorithm.solve(new int[][] {{-1}}));
    }

    private static int bruteCost(int[][] costs, int row, int used, int total) {
        if (row == costs.length) {
            return total;
        }
        int best = Integer.MAX_VALUE;
        for (int column = 0; column < costs.length; column++) {
            if ((used & (1 << column)) == 0) {
                best = Math.min(best, bruteCost(
                    costs, row + 1, used | (1 << column), total + costs[row][column]));
            }
        }
        return best;
    }
}
