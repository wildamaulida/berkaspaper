package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import java.util.List;
import org.junit.jupiter.api.Test;

class WusLineTest {
    @Test
    void drawsHorizontalLineWithUnitIntensityAndOrderedEndpoints() {
        List<WusLine.Pixel> pixels = WusLine.drawLine(1, 2, 3, 2);

        assertThat(pixels).extracting(pixel -> pixel.point).containsExactly(
            new Point(1, 2), new Point(1, 3), new Point(3, 2), new Point(3, 3),
            new Point(2, 2), new Point(2, 3));
        assertThat(pixels).extracting(pixel -> pixel.intensity).containsExactly(0.5, 0.0, 0.5, 0.0, 1.0, 0.0);
    }

    @Test
    void handlesSteepNegativeSlopeAndReversedEndpoints() {
        List<WusLine.Pixel> original = WusLine.drawLine(0, 0, 2, 4);
        List<WusLine.Pixel> reversed = WusLine.drawLine(2, 4, 0, 0);

        assertThat(original).hasSize(10);
        assertThat(original).allSatisfy(pixel -> assertThat(pixel.intensity).isBetween(0.0, 1.0));
        assertThat(reversed).hasSize(10);
        assertThat(WusLine.drawLine(3, 2, 1, 0)).hasSize(6);
    }

    @Test
    void pixelClampsIntensityToUnitInterval() {
        assertThat(new WusLine.Pixel(-1, 4, -0.5).intensity).isZero();
        assertThat(new WusLine.Pixel(-1, 4, 1.5).intensity).isEqualTo(1.0);
    }
}
