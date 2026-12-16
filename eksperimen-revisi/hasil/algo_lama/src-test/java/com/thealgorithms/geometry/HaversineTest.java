package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class HaversineTest {
    private static final double EPSILON = 1e-9;

    @Test
    void shouldCalculateKnownEquatorialAndAntipodalDistances() {
        assertThat(Haversine.haversine(0, 0, 0, 0)).isCloseTo(0.0, org.assertj.core.data.Offset.offset(EPSILON));
        assertThat(Haversine.haversine(0, 0, 0, 90))
            .isCloseTo(10007.543398010286, org.assertj.core.data.Offset.offset(EPSILON));
        assertThat(Haversine.haversine(0, 0, 0, 180))
            .isCloseTo(20015.086796020572, org.assertj.core.data.Offset.offset(EPSILON));
    }

    @Test
    void shouldBeSymmetricAndHandleLatitudeLongitudeWrapAndPoles() {
        double forward = Haversine.haversine(37.7749, -122.4194, 40.7128, -74.0060);
        double reverse = Haversine.haversine(40.7128, -74.0060, 37.7749, -122.4194);
        assertThat(forward).isCloseTo(reverse, org.assertj.core.data.Offset.offset(EPSILON));
        assertThat(Haversine.haversine(0, 179, 0, -179))
            .isCloseTo(222.3898532891175, org.assertj.core.data.Offset.offset(EPSILON));
        assertThat(Haversine.haversine(90, 0, 90, 180)).isCloseTo(0.0, org.assertj.core.data.Offset.offset(EPSILON));
    }

    @Test
    void shouldPropagateNonFiniteInputsWithoutInventingAValidDistance() {
        assertThat(Haversine.haversine(Double.NaN, 0, 0, 0)).isNaN();
        assertThat(Haversine.haversine(Double.POSITIVE_INFINITY, 0, 0, 0)).isNaN();
    }
}
