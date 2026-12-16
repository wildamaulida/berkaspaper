package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import java.util.List;
import org.junit.jupiter.api.Test;

final class BresenhamLineTest {
    @Test
    void shouldPlotKnownShallowSteepAndNegativeSlopeLines() {
        assertThat(BresenhamLine.findLine(0, 0, 4, 2))
            .containsExactly(new Point(0, 0), new Point(1, 0), new Point(2, 1), new Point(3, 1), new Point(4, 2));
        assertThat(BresenhamLine.findLine(0, 0, 2, 4))
            .containsExactly(new Point(0, 0), new Point(0, 1), new Point(1, 2), new Point(1, 3), new Point(2, 4));
        assertThat(BresenhamLine.findLine(0, 0, 3, -2))
            .containsExactly(new Point(0, 0), new Point(1, -1), new Point(2, -1), new Point(3, -2));
    }

    @Test
    void shouldIncludeEndpointsForReversedAxisAlignedAndDegenerateLines() {
        assertThat(BresenhamLine.findLine(4, 2, 0, 0))
            .containsExactly(new Point(4, 2), new Point(3, 2), new Point(2, 1), new Point(1, 1), new Point(0, 0));
        assertThat(BresenhamLine.findLine(-2, 3, -2, 0))
            .containsExactly(new Point(-2, 3), new Point(-2, 2), new Point(-2, 1), new Point(-2, 0));
        List<Point> point = BresenhamLine.findLine(7, -4, 7, -4);
        assertThat(point).containsExactly(new Point(7, -4));
    }
}
