package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class MidpointCircleTest {
    private static List<String> coordinates(List<int[]> points) {
        return points.stream().map(point -> point[0] + "," + point[1]).toList();
    }

    @Test
    void radiusZeroReturnsOnlyTheCenter() {
        assertThat(coordinates(MidpointCircle.generateCirclePoints(-2, 5, 0))).containsExactly("-2,5");
    }

    @Test
    void radiusTwoReturnsTheMidpointOctantRasterInGenerationOrder() {
        assertThat(coordinates(MidpointCircle.generateCirclePoints(0, 0, 2))).containsExactly(
            "2,0", "-2,0", "2,0", "-2,0", "0,2", "0,2", "0,-2", "0,-2",
            "2,1", "-2,1", "2,-1", "-2,-1", "1,2", "-1,2", "1,-2", "-1,-2",
            "1,2", "-1,2", "1,-2", "-1,-2", "2,1", "-2,1", "2,-1", "-2,-1");
    }
}
