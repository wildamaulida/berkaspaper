package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class KCentersTest {

    @Test
    @Tag("suspected-bug")
    void returnsMaximumNearestCenterDistanceForOneAndMultipleCenters() {
        int[][] distances = {{0, 2, 6, 10}, {2, 0, 4, 8}, {6, 4, 0, 5}, {10, 8, 5, 0}};

        assertThat(KCenters.findKCenters(distances, 1)).isEqualTo(10);
        assertThat(KCenters.findKCenters(distances, 2)).isEqualTo(5);
    }

    @Test
    @Tag("suspected-bug")
    void returnsZeroWhenEveryNodeIsSelectedAsACenter() {
        int[][] distances = {{0, 2, 6}, {2, 0, 4}, {6, 4, 0}};

        assertThat(KCenters.findKCenters(distances, 3)).isZero();
    }

    @Test
    void returnsZeroForCoincidentNodes() {
        int[][] distances = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};

        assertThat(KCenters.findKCenters(distances, 2)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void choosesTheFirstNodeWhenFarthestDistancesTie() {
        int[][] distances = {{0, 5, 5, 5}, {5, 0, 3, 2}, {5, 3, 0, 8}, {5, 2, 8, 0}};

        assertThat(KCenters.findKCenters(distances, 2)).isEqualTo(3);
    }

    @Test
    void rejectsAnEmptyDistanceMatrixByFailingAtTheFirstCenter() {
        assertThatThrownBy(() -> KCenters.findKCenters(new int[0][0], 1)).isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}
