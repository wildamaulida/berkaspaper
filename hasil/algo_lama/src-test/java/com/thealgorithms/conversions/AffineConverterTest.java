package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

final class AffineConverterTest {
    @Test
    void shouldConvertUsingSlopeAndIntercept() {
        AffineConverter affine = new AffineConverter(2.0, 3.0);

        assertThat(affine.convert(4.0)).isEqualTo(11.0);
        assertThat(affine.convert(-2.0)).isEqualTo(-1.0);
        assertThat(affine.convert(0.0)).isEqualTo(3.0);
    }

    @Test
    void shouldInvertAffineFunction() {
        AffineConverter affine = new AffineConverter(2.0, 3.0);

        AffineConverter inverse = affine.invert();

        assertThat(inverse.convert(11.0)).isEqualTo(4.0);
        assertThat(inverse.convert(3.0)).isEqualTo(0.0);
    }

    @Test
    void shouldComposeAffineFunctionsInTheCorrectOrder() {
        AffineConverter affine = new AffineConverter(2.0, 3.0);
        AffineConverter other = new AffineConverter(3.0, 5.0);

        assertThat(affine.compose(other).convert(2.0)).isEqualTo(25.0);
        assertThat(other.compose(affine).convert(2.0)).isEqualTo(26.0);
    }

    @ParameterizedTest
    @CsvSource({
        "2.0, 3.0, 4.0, 11.0",
        "-2.0, 3.0, 4.0, -5.0",
        "0.0, 3.0, 4.0, 3.0",
        "2.5, -1.5, 2.0, 3.5"
    })
    void shouldConvertParameterValues(
        double slope, double intercept, double input, double expected) {
        assertThat(new AffineConverter(slope, intercept).convert(input)).isEqualTo(expected);
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN})
    void shouldRejectNanSlope(double slope) {
        assertThatThrownBy(() -> new AffineConverter(slope, 0.0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Slope and intercept must be valid numbers.");
    }

    @Test
    void shouldRejectNanIntercept() {
        assertThatThrownBy(() -> new AffineConverter(1.0, Double.NaN))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Slope and intercept must be valid numbers.");
    }

    @Test
    void shouldRejectNanCoefficients() {
        assertThatThrownBy(() -> new AffineConverter(Double.NaN, 0.0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Slope and intercept must be valid numbers.");
        assertThatThrownBy(() -> new AffineConverter(1.0, Double.NaN))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldRequireNonzeroSlopeForInverse() {
        assertThatThrownBy(() -> new AffineConverter(0.0, 1.0).invert())
            .isInstanceOf(AssertionError.class)
            .hasMessage("Slope cannot be zero for inversion.");
    }

    @Test
    void shouldTreatNegativeZeroAsZeroForInverse() {
        assertThatThrownBy(() -> new AffineConverter(-0.0, 1.0).invert())
            .isInstanceOf(AssertionError.class)
            .hasMessage("Slope cannot be zero for inversion.");
    }

    @Test
    void shouldAllowInfiniteCoefficientsBecauseOnlyNanIsRejected() {
        AffineConverter positiveInfinity = new AffineConverter(Double.POSITIVE_INFINITY, 1.0);
        AffineConverter negativeInfinity = new AffineConverter(1.0, Double.NEGATIVE_INFINITY);

        assertThat(positiveInfinity.convert(1.0)).isPositive();
        assertThat(negativeInfinity.convert(1.0)).isNegative();
    }

    @Test
    void shouldComposeWithZeroCoefficients() {
        AffineConverter affine = new AffineConverter(0.0, 4.0);
        AffineConverter other = new AffineConverter(3.0, 5.0);

        assertThat(affine.compose(other).convert(10.0)).isEqualTo(4.0);
    }
}
