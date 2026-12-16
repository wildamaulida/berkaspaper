package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(3)
class TravelingSalesmanTest {
    @Test
    void bothSolversFindExactTourCostAndHandleEmptyOrSingletonGraphs() {
        int[][] distances = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
        };
        assertThat(TravelingSalesman.bruteForce(distances)).isEqualTo(80);
        assertThat(TravelingSalesman.dynamicProgramming(distances)).isEqualTo(80);
        assertThat(TravelingSalesman.bruteForce(new int[0][0])).isZero();
        assertThat(TravelingSalesman.dynamicProgramming(new int[0][0])).isZero();
        assertThat(TravelingSalesman.dynamicProgramming(new int[][] {{0}})).isZero();
    }

    @Test
    void handlesMissingEdgesAndCalculatesExplicitRoutes() {
        int[][] disconnected = {
            {0, 1, Integer.MAX_VALUE},
            {1, 0, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, Integer.MAX_VALUE, 0}
        };
        assertThat(TravelingSalesman.dynamicProgramming(disconnected)).isZero();
        assertThat(TravelingSalesman.bruteForce(disconnected)).isEqualTo(Integer.MAX_VALUE);
        assertThat(TravelingSalesman.calculateDistance(
            new int[][] {{0, 2}, {3, 0}}, List.of(0, 1))).isEqualTo(5);
        assertThat(TravelingSalesman.calculateDistance(
            disconnected, List.of(0, 1, 2))).isEqualTo(Integer.MAX_VALUE);
        assertThatIllegalArgumentException().isThrownBy(
            () -> TravelingSalesman.dynamicProgramming(new int[][] {{0, 1}, {0}}));
    }

    @Test
    void dynamicProgrammingMatchesBruteForceOnSeededCompleteGraphs() {
        Random random = new Random(3307);
        for (int sample = 0; sample < 20; sample++) {
            int n = 2 + random.nextInt(7);
            int[][] distance = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    distance[i][j] = i == j ? 0 : random.nextInt(30);
                }
            }
            assertThat(TravelingSalesman.dynamicProgramming(distance))
                .as("sample %s", sample)
                .isEqualTo(TravelingSalesman.bruteForce(distance));
        }
    }
}
