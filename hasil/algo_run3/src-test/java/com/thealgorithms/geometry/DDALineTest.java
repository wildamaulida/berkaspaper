package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import org.junit.jupiter.api.Test;

class DDALineTest {
    @Test
    void rasterizesHorizontalAndZeroLengthLines() {
        assertThat(DDALine.findLine(1, 2, 4, 2))
            .containsExactly(new Point(1, 2), new Point(2, 2), new Point(3, 2), new Point(4, 2));
        assertThat(DDALine.findLine(3, -1, 3, -1)).containsExactly(new Point(3, -1));
    }

    @Test
    void roundsCoordinatesAlongNegativeSlope() {
        assertThat(DDALine.findLine(0, 3, 3, 0))
            .containsExactly(new Point(0, 3), new Point(1, 2), new Point(2, 1), new Point(3, 0));
    }
}
