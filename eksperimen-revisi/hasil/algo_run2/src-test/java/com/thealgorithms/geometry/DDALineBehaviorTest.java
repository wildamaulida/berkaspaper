package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class DDALineBehaviorTest {

    @Test
    void drawsHorizontalVerticalAndDiagonalLinesWithRoundedCoordinates() {
        assertThat(DDALine.findLine(1, 2, 4, 2))
            .containsExactly(new Point(1, 2), new Point(2, 2), new Point(3, 2), new Point(4, 2));
        assertThat(DDALine.findLine(-1, -1, -1, 2))
            .containsExactly(new Point(-1, -1), new Point(-1, 0), new Point(-1, 1), new Point(-1, 2));
        assertThat(DDALine.findLine(0, 0, 3, 3))
            .containsExactly(new Point(0, 0), new Point(1, 1), new Point(2, 2), new Point(3, 3));
    }

    @Test
    void drawsDescendingLinesAndKeepsTheRequestedEndpointOrder() {
        assertThat(DDALine.findLine(0, 2, 3, -1))
            .containsExactly(new Point(0, 2), new Point(1, 1), new Point(2, 0), new Point(3, -1));
        assertThat(DDALine.findLine(3, 3, 0, 0))
            .containsExactly(new Point(3, 3), new Point(2, 2), new Point(1, 1), new Point(0, 0));
    }

    @Test
    @Tag("suspected-bug")
    void aZeroLengthLineShouldReturnItsInputPoint() {
        assertThat(DDALine.findLine(4, -2, 4, -2)).containsExactly(new Point(4, -2));
    }
}
