package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import java.util.List;
import org.junit.jupiter.api.Test;

final class WusLineTest {
    private static final double EPSILON = 1e-9;

    @Test
    void shouldClampPixelIntensityAndPreservePixelCoordinates() {
        assertThat(new WusLine.Pixel(2, -3, -1.0).point).isEqualTo(new Point(2, -3));
        assertThat(new WusLine.Pixel(2, -3, -1.0).intensity).isCloseTo(0.0, org.assertj.core.data.Offset.offset(EPSILON));
        assertThat(new WusLine.Pixel(2, -3, 2.0).intensity).isCloseTo(1.0, org.assertj.core.data.Offset.offset(EPSILON));
        assertThat(new WusLine.Pixel(2, -3, 0.25).intensity).isCloseTo(0.25, org.assertj.core.data.Offset.offset(EPSILON));
    }

    @Test
    void shouldDrawHorizontalAndVerticalLinesWithBoundedIntensities() {
        List<WusLine.Pixel> horizontal = WusLine.drawLine(0, 0, 3, 0);
        assertThat(horizontal).hasSize(8);
        assertThat(horizontal).allSatisfy(pixel -> assertThat(pixel.intensity).isBetween(0.0, 1.0));
        assertThat(horizontal.stream().map(pixel -> pixel.point).toList())
            .contains(new Point(0, 0), new Point(1, 0), new Point(2, 0), new Point(3, 0));

        List<WusLine.Pixel> vertical = WusLine.drawLine(2, -1, 2, 2);
        assertThat(vertical).allSatisfy(pixel -> assertThat(pixel.intensity).isBetween(0.0, 1.0));
        assertThat(vertical.stream().map(pixel -> pixel.point).toList())
            .contains(new Point(2, -1), new Point(2, 0), new Point(2, 1), new Point(2, 2));
    }

    @Test
    void shouldHandleReversedSteepAndZeroLengthLines() {
        List<WusLine.Pixel> reversed = WusLine.drawLine(4, 3, 0, 0);
        assertThat(reversed).allSatisfy(pixel -> assertThat(pixel.intensity).isBetween(0.0, 1.0));
        assertThat(reversed.stream().map(pixel -> pixel.point).toList())
            .contains(new Point(0, 0), new Point(4, 3));

        List<WusLine.Pixel> point = WusLine.drawLine(-2, 5, -2, 5);
        assertThat(point).hasSize(4);
        assertThat(point.stream().map(pixel -> pixel.point).toList())
            .containsOnly(new Point(-2, 5), new Point(-2, 6));
        assertThat(point.stream().mapToDouble(pixel -> pixel.intensity).sum())
            .isCloseTo(1.0, org.assertj.core.data.Offset.offset(EPSILON));
    }

    @Test
    @org.junit.jupiter.api.Tag("suspected-bug")
    void shouldPlotAZeroLengthLineOnlyAtItsEndpoint() {
        assertThat(WusLine.drawLine(-2, 5, -2, 5))
            .allSatisfy(pixel -> assertThat(pixel.point).isEqualTo(new Point(-2, 5)));
    }
}
