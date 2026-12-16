package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HaversineBehaviorTest {

    @Test
    void returnsZeroForTheSameLocationAndIsSymmetric() {
        assertThat(Haversine.haversine(37.7749, -122.4194, 37.7749, -122.4194)).isZero();
        double forward = Haversine.haversine(40.7128, -74.0060, 51.5074, -0.1278);
        double reverse = Haversine.haversine(51.5074, -0.1278, 40.7128, -74.0060);

        assertThat(forward).isCloseTo(5570.222, org.assertj.core.data.Offset.offset(0.01));
        assertThat(reverse).isEqualTo(forward);
    }

    @Test
    void computesKnownEquatorialAndMeridionalQuarterCircumferences() {
        assertThat(Haversine.haversine(0, 0, 0, 90)).isCloseTo(10007.5434, org.assertj.core.data.Offset.offset(0.001));
        assertThat(Haversine.haversine(0, 0, 90, 0)).isCloseTo(10007.5434, org.assertj.core.data.Offset.offset(0.001));
    }
}
