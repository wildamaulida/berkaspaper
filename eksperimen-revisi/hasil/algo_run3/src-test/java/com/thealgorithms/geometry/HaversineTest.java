package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HaversineTest {
    @Test
    void identicalCoordinatesHaveZeroDistance() {
        assertThat(Haversine.haversine(37.7749, -122.4194, 37.7749, -122.4194)).isZero();
    }

    @Test
    void computesEquatorialAndAntipodalDistances() {
        assertThat(Haversine.haversine(0, 0, 0, 1)).isCloseTo(111.1949, org.assertj.core.data.Offset.offset(0.001));
        assertThat(Haversine.haversine(0, 0, 0, 180)).isCloseTo(20_015.0868, org.assertj.core.data.Offset.offset(0.001));
    }
}
