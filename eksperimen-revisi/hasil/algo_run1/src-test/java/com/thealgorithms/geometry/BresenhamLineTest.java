package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import org.junit.jupiter.api.Test;

class BresenhamLineTest {
    @Test
    void drawsHorizontalVerticalAndSinglePointLinesIncludingEndpoints() {
        assertThat(BresenhamLine.findLine(-2, 3, 1, 3)).containsExactly(
            new Point(-2, 3), new Point(-1, 3), new Point(0, 3), new Point(1, 3));
        assertThat(BresenhamLine.findLine(2, -1, 2, 2)).containsExactly(
            new Point(2, -1), new Point(2, 0), new Point(2, 1), new Point(2, 2));
        assertThat(BresenhamLine.findLine(-4, 7, -4, 7)).containsExactly(new Point(-4, 7));
    }

    @Test
    void drawsSteepAndNegativeSlopeLinesFromStartToEnd() {
        assertThat(BresenhamLine.findLine(0, 0, 2, 4)).containsExactly(
            new Point(0, 0), new Point(0, 1), new Point(1, 2), new Point(1, 3), new Point(2, 4));
        assertThat(BresenhamLine.findLine(2, 1, -1, -2)).containsExactly(
            new Point(2, 1), new Point(1, 0), new Point(0, -1), new Point(-1, -2));
    }

}
