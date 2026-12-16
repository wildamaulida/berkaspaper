package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class KCentersTest {
    @Test
    void characterizesCurrentOneCenterAndAllCenterResults() {
        int[][] distances = {{0, 4, 8}, {4, 0, 5}, {8, 5, 0}};
        assertThat(KCenters.findKCenters(distances, 1)).isEqualTo(Integer.MAX_VALUE);
        assertThat(KCenters.findKCenters(distances, 2)).isEqualTo(8);
        assertThat(KCenters.findKCenters(distances, 3)).isEqualTo(4);
    }

    @Test
    @Tag("suspected-bug")
    void returnsMaximumNearestCenterDistanceForCanonicalAndKEqualsN() {
        int[][] distances = {{0, 4, 8}, {4, 0, 5}, {8, 5, 0}};
        assertThat(KCenters.findKCenters(distances, 1)).isEqualTo(8);
        assertThat(KCenters.findKCenters(distances, 2)).isEqualTo(4);
        assertThat(KCenters.findKCenters(distances, distances.length)).isZero();
    }

    @Test
    void rejectsEmptyDistanceMatrixAndTooManyCentersWithExactIndexException() {
        assertThatThrownBy(() -> KCenters.findKCenters(new int[0][0], 1)).isInstanceOf(ArrayIndexOutOfBoundsException.class);
        int[][] distances = {{0, 1}, {1, 0}};
        assertThatThrownBy(() -> KCenters.findKCenters(distances, 3)).isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}
