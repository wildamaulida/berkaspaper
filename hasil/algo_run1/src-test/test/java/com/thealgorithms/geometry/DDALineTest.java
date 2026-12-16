package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class DDALineTest {
    @Test
    void drawsHorizontalAndVerticalLinesWithBothEndpoints() {
        assertThat(DDALine.findLine(-2, 3, 1, 3)).containsExactly(
            new Point(-2, 3), new Point(-1, 3), new Point(0, 3), new Point(1, 3));
        assertThat(DDALine.findLine(2, -1, 2, 2)).containsExactly(
            new Point(2, -1), new Point(2, 0), new Point(2, 1), new Point(2, 2));
    }

    @Test
    void roundsDiagonalCoordinatesAndSupportsNegativeSlope() {
        assertThat(DDALine.findLine(0, 0, 3, 2)).containsExactly(
            new Point(0, 0), new Point(1, 1), new Point(2, 1), new Point(3, 2));
        assertThat(DDALine.findLine(1, 2, -1, -2)).containsExactly(
            new Point(1, 2), new Point(1, 1), new Point(0, 0), new Point(0, -1), new Point(-1, -2));
    }

    @Tag("suspected-bug")
    @Test
    void zeroLengthLineShouldReturnItsInputPoint() {
        assertThat(DDALine.findLine(4, -3, 4, -3)).containsExactly(new Point(4, -3));
    }
}
