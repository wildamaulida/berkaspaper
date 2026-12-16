package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class WusLineBehaviorTest {

    @Test
    void horizontalLineEmitsEndpointGapsAndFullIntensityInteriorPixels() {
        assertThat(pixels(WusLine.drawLine(0, 0, 2, 0)))
            .containsExactly(
                new PixelValue(0, 0, 0.5), new PixelValue(0, 1, 0.0),
                new PixelValue(2, 0, 0.5), new PixelValue(2, 1, 0.0),
                new PixelValue(1, 0, 1.0), new PixelValue(1, 1, 0.0));
    }

    @Test
    void verticalSteepAndNegativeSlopeLinesPreservePixelCoordinatesAndWeights() {
        assertThat(pixels(WusLine.drawLine(1, 0, 1, 2)))
            .containsExactly(
                new PixelValue(1, 0, 0.5), new PixelValue(2, 0, 0.0),
                new PixelValue(1, 2, 0.5), new PixelValue(2, 2, 0.0),
                new PixelValue(1, 1, 1.0), new PixelValue(2, 1, 0.0));
        assertThat(pixels(WusLine.drawLine(0, 0, 2, 1)))
            .containsExactly(
                new PixelValue(0, 0, 0.5), new PixelValue(0, 1, 0.0),
                new PixelValue(2, 1, 0.5), new PixelValue(2, 2, 0.0),
                new PixelValue(1, 0, 0.5), new PixelValue(1, 1, 0.5));
        assertThat(pixels(WusLine.drawLine(2, 1, 0, 0))).containsExactlyElementsOf(pixels(WusLine.drawLine(0, 0, 2, 1)));
    }

    @Test
    void pixelIntensityIsClampedToTheDocumentedRange() {
        assertThat(new WusLine.Pixel(2, -3, 4.0).intensity).isEqualTo(1.0);
        assertThat(new WusLine.Pixel(2, -3, -1.0).intensity).isZero();
        assertThat(new WusLine.Pixel(2, -3, 0.25).point).isEqualTo(new Point(2, -3));
    }

    @Test
    @Tag("suspected-bug")
    void zeroLengthLineShouldProduceOneFullyCoveredPixel() {
        assertThat(pixels(WusLine.drawLine(2, 3, 2, 3))).containsExactly(new PixelValue(2, 3, 1.0));
    }

    private static List<PixelValue> pixels(List<WusLine.Pixel> pixels) {
        return pixels.stream()
            .map(pixel -> new PixelValue(pixel.point.x, pixel.point.y, pixel.intensity))
            .toList();
    }

    private record PixelValue(int x, int y, double intensity) {}
}
