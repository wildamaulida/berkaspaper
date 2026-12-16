package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import java.util.List;
import org.junit.jupiter.api.Test;

class BresenhamLineBehaviorTest {

    @Test
    void drawsHorizontalVerticalAndDiagonalLinesIncludingBothEndpoints() {
        assertThat(BresenhamLine.findLine(1, 2, 4, 2))
            .containsExactly(new Point(1, 2), new Point(2, 2), new Point(3, 2), new Point(4, 2));
        assertThat(BresenhamLine.findLine(-1, 2, -1, -1))
            .containsExactly(new Point(-1, 2), new Point(-1, 1), new Point(-1, 0), new Point(-1, -1));
        assertThat(BresenhamLine.findLine(0, 0, 3, 3))
            .containsExactly(new Point(0, 0), new Point(1, 1), new Point(2, 2), new Point(3, 3));
    }

    @Test
    void handlesSteepAndNegativeSlopeLinesInEitherDirection() {
        List<Point> expected = List.of(new Point(0, 0), new Point(1, 1), new Point(1, 2), new Point(2, 3));
        assertThat(BresenhamLine.findLine(0, 0, 2, 3)).containsExactlyElementsOf(expected);
        assertThat(BresenhamLine.findLine(2, 3, 0, 0)).containsExactlyElementsOf(expected.reversed());
        assertThat(BresenhamLine.findLine(0, 2, 3, -1))
            .containsExactly(new Point(0, 2), new Point(1, 1), new Point(2, 0), new Point(3, -1));
    }

    @Test
    void aSinglePointSegmentContainsOnlyItsEndpoint() {
        assertThat(BresenhamLine.findLine(-3, 4, -3, 4)).containsExactly(new Point(-3, 4));
    }
}
