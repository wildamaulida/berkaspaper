package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class KCentersTest {
    private static final int[][] DISTANCES = {
        {0, 2, 8, 5},
        {2, 0, 6, 3},
        {8, 6, 0, 4},
        {5, 3, 4, 0}
    };

    @Test
    @Tag("suspected-bug")
    void returnsTheMaximumNearestCenterDistance() {
        assertThat(KCenters.findKCenters(DISTANCES, 1)).isEqualTo(8);
        assertThat(KCenters.findKCenters(DISTANCES, 2)).isEqualTo(4);
    }

    @Test
    @Tag("suspected-bug")
    void returnsZeroWhenEveryPointIsACenterOrThereIsOnePoint() {
        assertThat(KCenters.findKCenters(DISTANCES, 4)).isZero();
        assertThat(KCenters.findKCenters(new int[][] {{0}}, 1)).isZero();
    }

    @Test
    void returnsZeroForCoincidentPointsWhenEachIsSelected() {
        assertThat(KCenters.findKCenters(new int[][] {{0, 0}, {0, 0}}, 2)).isZero();
    }
}
