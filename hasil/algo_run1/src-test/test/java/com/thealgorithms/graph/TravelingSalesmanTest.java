package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;

class TravelingSalesmanTest {
    private static final int[][] DISTANCES = {
        {0, 10, 15, 20},
        {10, 0, 35, 25},
        {15, 35, 0, 30},
        {20, 25, 30, 0}
    };

    @Test
    void bothAlgorithmsFindTheMinimumRoundTrip() {
        assertThat(TravelingSalesman.bruteForce(DISTANCES)).isEqualTo(80);
        assertThat(TravelingSalesman.dynamicProgramming(DISTANCES)).isEqualTo(80);
    }

    @Test
    void calculatesRouteDistanceAndHandlesSmallInputs() {
        assertThat(TravelingSalesman.calculateDistance(DISTANCES, List.of(0, 1, 3, 2))).isEqualTo(80);
        assertThat(TravelingSalesman.calculateDistance(
            new int[][] {{0, Integer.MAX_VALUE}, {Integer.MAX_VALUE, 0}}, List.of(0, 1)))
            .isEqualTo(Integer.MAX_VALUE);
        assertThat(TravelingSalesman.bruteForce(new int[][] {{0}})).isZero();
        assertThat(TravelingSalesman.dynamicProgramming(new int[0][0])).isZero();
    }

    @Test
    void dynamicProgrammingRejectsNonSquareMatrix() {
        assertThatIllegalArgumentException()
            .isThrownBy(() -> TravelingSalesman.dynamicProgramming(new int[][] {{1, 2}}));
    }
}
