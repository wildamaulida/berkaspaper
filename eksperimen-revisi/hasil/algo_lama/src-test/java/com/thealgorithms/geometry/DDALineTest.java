package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import org.junit.jupiter.api.Test;

final class DDALineTest {
    @Test
    void shouldPlotAnalyticLinesUsingRoundedDdaCoordinates() {
        assertThat(DDALine.findLine(0, 0, 4, 2))
            .containsExactly(new Point(0, 0), new Point(1, 1), new Point(2, 1), new Point(3, 2), new Point(4, 2));
        assertThat(DDALine.findLine(-2, 1, -2, -2))
            .containsExactly(new Point(-2, 1), new Point(-2, 0), new Point(-2, -1), new Point(-2, -2));
    }

    @Test
    void shouldIncludeTheSinglePointForZeroLengthInput() {
        assertThat(DDALine.findLine(5, -3, 5, -3)).containsExactly(new Point(5, -3));
    }
}
