package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CoordinateConverterTest {

    @Test
    void convertsBetweenCartesianAndPolarCoordinates() {
        double[] polar = CoordinateConverter.cartesianToPolar(3, 4);
        assertThat(polar[0]).isEqualTo(5.0);
        assertThat(polar[1]).isCloseTo(53.13010235415598, org.assertj.core.data.Offset.offset(1e-12));
        double[] cartesian = CoordinateConverter.polarToCartesian(2, 180);
        assertThat(cartesian[0]).isCloseTo(-2.0, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(cartesian[1]).isCloseTo(0.0, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(CoordinateConverter.polarToCartesian(0, 45)).containsExactly(0.0, 0.0);
    }

    @Test
    void rejectsNonFiniteInputsAndNegativeRadius() {
        assertThatThrownBy(() -> CoordinateConverter.cartesianToPolar(Double.POSITIVE_INFINITY, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CoordinateConverter.cartesianToPolar(0, Double.NaN)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CoordinateConverter.polarToCartesian(-1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CoordinateConverter.polarToCartesian(1, Double.NaN)).isInstanceOf(IllegalArgumentException.class);
    }
}
