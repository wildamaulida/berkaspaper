package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class WusLineTest {
    @Test
    void rasterizesHorizontalLineWithExactEndpointAndInteriorIntensities() {
        List<WusLine.Pixel> pixels = WusLine.drawLine(0, 0, 2, 0);
        assertThat(pixels).hasSize(6);
        assertPixel(pixels.get(0), 0, 0, 0.5);
        assertPixel(pixels.get(1), 0, 1, 0.0);
        assertPixel(pixels.get(2), 2, 0, 0.5);
        assertPixel(pixels.get(3), 2, 1, 0.0);
        assertPixel(pixels.get(4), 1, 0, 1.0);
        assertPixel(pixels.get(5), 1, 1, 0.0);
    }

    @Test
    void supportsSteepAndReversedLinesAndClampsPixelIntensity() {
        List<WusLine.Pixel> steep = WusLine.drawLine(1, 1, 1, 3);
        assertThat(steep).hasSize(6);
        assertPixel(steep.get(0), 1, 1, 0.5);
        assertPixel(steep.get(4), 1, 2, 1.0);
        assertPixel(steep.get(2), 1, 3, 0.5);
        List<WusLine.Pixel> reversed = WusLine.drawLine(2, 0, 0, 0);
        assertPixel(reversed.get(0), 0, 0, 0.5);
        assertPixel(reversed.get(2), 2, 0, 0.5);
        assertThat(new WusLine.Pixel(0, 0, 2.0).intensity).isEqualTo(1.0);
        assertThat(new WusLine.Pixel(0, 0, -1.0).intensity).isZero();
    }

    @Test
    void drawsZeroLengthLineWithEndpointCoverage() {
        List<WusLine.Pixel> pixels = WusLine.drawLine(3, -2, 3, -2);
        assertThat(pixels).hasSize(4);
        assertPixel(pixels.get(0), 3, -2, 0.5);
        assertPixel(pixels.get(1), 3, -1, 0.0);
        assertPixel(pixels.get(2), 3, -2, 0.5);
        assertPixel(pixels.get(3), 3, -1, 0.0);
    }

    private static void assertPixel(WusLine.Pixel pixel, int x, int y, double intensity) {
        assertThat(pixel.point.x).isEqualTo(x);
        assertThat(pixel.point.y).isEqualTo(y);
        assertThat(pixel.intensity).isEqualTo(intensity);
    }
}
