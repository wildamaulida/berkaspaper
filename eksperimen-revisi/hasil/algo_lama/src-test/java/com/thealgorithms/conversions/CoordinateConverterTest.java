package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class CoordinateConverterTest {
    @Test
    void shouldMatchCartesianPolarMathAndRoundTrip() {
        double[] polar = CoordinateConverter.cartesianToPolar(3.0, 4.0);
        assertThat(polar[0]).isEqualTo(5.0);
        assertThat(polar[1]).isEqualTo(Math.toDegrees(Math.atan2(4.0, 3.0)));

        double[] cartesian = CoordinateConverter.polarToCartesian(polar[0], polar[1]);
        assertThat(cartesian[0]).isCloseTo(3.0, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(cartesian[1]).isCloseTo(4.0, org.assertj.core.data.Offset.offset(1e-12));
    }

    @Test
    void shouldRejectNonFiniteCartesianCoordinatesAndPolarAngles() {
        assertThatThrownBy(() -> CoordinateConverter.cartesianToPolar(Double.POSITIVE_INFINITY, 0.0))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("x and y must be finite numbers.");
        assertThatThrownBy(() -> CoordinateConverter.cartesianToPolar(0.0, Double.NaN))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CoordinateConverter.polarToCartesian(-1.0, 0.0))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Radius (r) must be non-negative.");
        assertThatThrownBy(() -> CoordinateConverter.polarToCartesian(1.0, Double.NaN))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Theta (angle) must be a finite number.");
    }
}
