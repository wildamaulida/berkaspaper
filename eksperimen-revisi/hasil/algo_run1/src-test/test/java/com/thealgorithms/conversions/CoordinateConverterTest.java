package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class CoordinateConverterTest {
    @Test
    void convertsCartesianAndPolarCoordinates() {
        assertThat(CoordinateConverter.cartesianToPolar(3, 4)).containsExactly(5, Math.toDegrees(Math.atan2(4, 3)));
        assertThat(CoordinateConverter.polarToCartesian(2, 90)[0]).isCloseTo(0, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(CoordinateConverter.polarToCartesian(2, 90)[1]).isCloseTo(2, org.assertj.core.data.Offset.offset(1e-12));
        assertThat(CoordinateConverter.cartesianToPolar(0, 0)).containsExactly(0, 0);
    }

    @Test
    void rejectsNonFiniteCoordinatesAndNegativeRadius() {
        assertThatIllegalArgumentException().isThrownBy(() -> CoordinateConverter.cartesianToPolar(Double.NaN, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> CoordinateConverter.cartesianToPolar(0, Double.POSITIVE_INFINITY));
        assertThatIllegalArgumentException().isThrownBy(() -> CoordinateConverter.polarToCartesian(-1, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> CoordinateConverter.polarToCartesian(1, Double.POSITIVE_INFINITY));
    }
}
