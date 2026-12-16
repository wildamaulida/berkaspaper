package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class MidpointCircleBehaviorTest {

    @Test
    void radiusZeroReturnsOnlyTheTranslatedCenter() {
        assertThat(coordinates(MidpointCircle.generateCirclePoints(-2, 5, 0)))
            .containsExactly("[-2, 5]");
    }

    @Test
    void radiusOneProducesTheFourCardinalLocationsWithSymmetricDuplicates() {
        assertThat(coordinates(MidpointCircle.generateCirclePoints(3, -1, 1)))
            .containsExactly("[4, -1]", "[2, -1]", "[4, -1]", "[2, -1]",
                "[3, 0]", "[3, 0]", "[3, -2]", "[3, -2]",
                "[4, 0]", "[2, 0]", "[4, -2]", "[2, -2]",
                "[4, 0]", "[2, 0]", "[4, -2]", "[2, -2]");
    }

    @Test
    void radiusTwoFollowsTheMidpointStepsInAllEightOctants() {
        assertThat(coordinates(MidpointCircle.generateCirclePoints(0, 0, 2)))
            .containsExactly("[2, 0]", "[-2, 0]", "[2, 0]", "[-2, 0]", "[0, 2]", "[0, 2]", "[0, -2]", "[0, -2]",
                "[2, 1]", "[-2, 1]", "[2, -1]", "[-2, -1]", "[1, 2]", "[-1, 2]", "[1, -2]", "[-1, -2]",
                "[1, 2]", "[-1, 2]", "[1, -2]", "[-1, -2]", "[2, 1]", "[-2, 1]", "[2, -1]", "[-2, -1]");
    }

    private static List<String> coordinates(List<int[]> points) {
        return points.stream().map(Arrays::toString).toList();
    }
}
