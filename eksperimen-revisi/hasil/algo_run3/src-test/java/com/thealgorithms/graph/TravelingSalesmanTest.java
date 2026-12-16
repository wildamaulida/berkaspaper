package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class TravelingSalesmanTest {
    @Test
    void bothSolversFindMinimumTourAndHandleMissingEdges() {
        int[][] distances = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
        };
        assertThat(TravelingSalesman.bruteForce(distances)).isEqualTo(80);
        assertThat(TravelingSalesman.dynamicProgramming(distances)).isEqualTo(80);

        int[][] incomplete = {{0, 1, Integer.MAX_VALUE}, {1, 0, 2}, {2, 2, 0}};
        assertThat(TravelingSalesman.bruteForce(incomplete)).isEqualTo(5);
        assertThat(TravelingSalesman.dynamicProgramming(incomplete)).isEqualTo(5);
        assertThat(TravelingSalesman.bruteForce(new int[][] {{0}})).isZero();
        assertThat(TravelingSalesman.dynamicProgramming(new int[0][0])).isZero();
    }

    @Test
    void calculatesClosedRouteAndRejectsNonSquareDynamicInput() {
        assertThat(TravelingSalesman.calculateDistance(
            new int[][] {{0, 3, 8}, {4, 0, 2}, {1, 7, 0}}, List.of(0, 1, 2))).isEqualTo(6);
        assertThat(TravelingSalesman.calculateDistance(
            new int[][] {{0, Integer.MAX_VALUE}, {1, 0}}, List.of(0, 1))).isEqualTo(Integer.MAX_VALUE);
        assertThatThrownBy(() -> TravelingSalesman.dynamicProgramming(new int[][] {{0, 1}, {1}}))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void dynamicProgrammingUsesSameNoTourResultAsBruteForce() {
        int[][] noTour = {
            {0, 1, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, 0, 2},
            {Integer.MAX_VALUE, Integer.MAX_VALUE, 0}
        };
        assertThat(TravelingSalesman.bruteForce(noTour)).isEqualTo(Integer.MAX_VALUE);
        assertThat(TravelingSalesman.dynamicProgramming(noTour)).isEqualTo(Integer.MAX_VALUE);
    }
}
