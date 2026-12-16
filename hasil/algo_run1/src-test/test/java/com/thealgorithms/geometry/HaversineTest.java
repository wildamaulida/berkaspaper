package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HaversineTest {
    @Test
    void identicalCoordinatesHaveZeroDistance() {
        assertThat(Haversine.haversine(-33.9, 151.2, -33.9, 151.2)).isZero();
    }

    @Test
    void equatorialQuarterAndHalfCircumferenceMatchIndependentDistances() {
        assertThat(Haversine.haversine(0, 0, 0, 90)).isCloseTo(10007.543, within(0.01));
        assertThat(Haversine.haversine(0, 0, 0, 180)).isCloseTo(20015.087, within(0.01));
    }

    @Test
    void distanceIsSymmetricAndHandlesNegativeCoordinates() {
        double forward = Haversine.haversine(-40, -70, 25, 110);
        double reverse = Haversine.haversine(25, 110, -40, -70);

        assertThat(forward).isCloseTo(18347.163, within(0.01));
        assertThat(reverse).isEqualTo(forward);
    }

    private static org.assertj.core.data.Offset<Double> within(double tolerance) {
        return org.assertj.core.data.Offset.offset(tolerance);
    }
}
