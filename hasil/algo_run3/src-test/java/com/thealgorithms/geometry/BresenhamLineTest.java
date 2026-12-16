package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Point;
import org.junit.jupiter.api.Test;

class BresenhamLineTest {
    @Test
    void rasterizesHorizontalAndSinglePointLines() {
        assertThat(BresenhamLine.findLine(1, 2, 4, 2))
            .containsExactly(new Point(1, 2), new Point(2, 2), new Point(3, 2), new Point(4, 2));
        assertThat(BresenhamLine.findLine(-2, 5, -2, 5)).containsExactly(new Point(-2, 5));
    }

    @Test
    void rasterizesSteepAndNegativeSlopeLinesInEndpointOrder() {
        assertThat(BresenhamLine.findLine(1, 1, 3, 5))
            .containsExactly(new Point(1, 1), new Point(1, 2), new Point(2, 3), new Point(2, 4), new Point(3, 5));
        assertThat(BresenhamLine.findLine(3, 2, 0, 5))
            .containsExactly(new Point(3, 2), new Point(2, 3), new Point(1, 4), new Point(0, 5));
    }

    @Test
    void rasterizesShallowAndReversedLines() {
        assertThat(BresenhamLine.findLine(0, 0, 4, 1))
            .containsExactly(new Point(0, 0), new Point(1, 0), new Point(2, 0), new Point(3, 1), new Point(4, 1));
        assertThat(BresenhamLine.findLine(4, 1, 0, 0))
            .containsExactly(new Point(4, 1), new Point(3, 1), new Point(2, 1), new Point(1, 0), new Point(0, 0));
    }

    @Test
    void rasterizesVerticalLines() {
        assertThat(BresenhamLine.findLine(2, -1, 2, 2))
            .containsExactly(new Point(2, -1), new Point(2, 0), new Point(2, 1), new Point(2, 2));
    }
}
