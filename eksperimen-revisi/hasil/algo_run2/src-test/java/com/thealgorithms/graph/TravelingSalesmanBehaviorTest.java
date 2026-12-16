package com.thealgorithms.graph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class TravelingSalesmanBehaviorTest {

    @Test
    void bruteForceAndDynamicProgrammingFindSameMinimumTour() {
        int[][] distances = {{0, 10, 15, 20}, {10, 0, 35, 25}, {15, 35, 0, 30}, {20, 25, 30, 0}};
        assertThat(TravelingSalesman.bruteForce(distances)).isEqualTo(80);
        assertThat(TravelingSalesman.dynamicProgramming(distances)).isEqualTo(80);
        assertThat(TravelingSalesman.calculateDistance(distances, List.of(0, 1, 3, 2))).isEqualTo(80);
    }

    @Test
    void handlesSmallAndUnreachableTours() {
        assertThat(TravelingSalesman.bruteForce(new int[0][0])).isZero();
        assertThat(TravelingSalesman.bruteForce(new int[][] {{0}})).isZero();
        assertThat(TravelingSalesman.dynamicProgramming(new int[0][0])).isZero();
        assertThat(TravelingSalesman.dynamicProgramming(new int[][] {{0}})).isZero();

        int[][] noTour = {{0, 1, Integer.MAX_VALUE}, {Integer.MAX_VALUE, 0, 1}, {Integer.MAX_VALUE, 1, 0}};
        assertThat(TravelingSalesman.calculateDistance(noTour, List.of(0, 2, 1))).isEqualTo(Integer.MAX_VALUE);
        assertThat(TravelingSalesman.bruteForce(noTour)).isEqualTo(Integer.MAX_VALUE);
        assertThat(TravelingSalesman.dynamicProgramming(noTour)).isZero();
    }

    @Test
    void rejectsNonSquareDynamicProgrammingInput() {
        assertThatThrownBy(() -> TravelingSalesman.dynamicProgramming(new int[][] {{1, 2}}))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
