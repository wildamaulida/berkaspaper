package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class MidpointEllipseTest {
    private static List<String> coordinates(List<int[]> points) {
        return points.stream().map(point -> point[0] + "," + point[1]).toList();
    }

    @Test
    void handlesPointAndDegenerateAxisCases() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(2, -1, 0, 0))).containsExactly("2,-1");
        assertThat(coordinates(MidpointEllipse.drawEllipse(2, -1, 0, 2))).containsExactly("2,-3", "2,-2", "2,-1", "2,0", "2,1");
        assertThat(coordinates(MidpointEllipse.drawEllipse(2, -1, 2, 0))).containsExactly("0,-1", "1,-1", "2,-1", "3,-1", "4,-1");
    }

    @Test
    void rasterizesNonDegenerateEllipseInSymmetricOrder() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 2, 1))).containsExactly(
            "0,1", "0,1", "0,-1", "0,-1",
            "1,1", "-1,1", "1,-1", "-1,-1",
            "2,0", "-2,0", "2,0", "-2,0");
    }

    @Test
    void rasterizesSmallCircleWithExactSymmetricSamples() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 1, 1))).containsExactly(
            "0,1", "0,1", "0,-1", "0,-1",
            "1,0", "-1,0", "1,0", "-1,0");
    }

    @Test
    void advancesBothEllipseCoordinatesWhenTheSecondDecisionIsNonpositive() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 2, 4))).containsExactly(
            "0,4", "0,4", "0,-4", "0,-4",
            "1,3", "-1,3", "1,-3", "-1,-3",
            "2,2", "-2,2", "2,-2", "-2,-2",
            "2,1", "-2,1", "2,-1", "-2,-1",
            "2,0", "-2,0", "2,0", "-2,0");
    }
}
