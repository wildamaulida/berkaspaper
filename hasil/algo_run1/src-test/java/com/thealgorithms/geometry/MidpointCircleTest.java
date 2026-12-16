package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MidpointCircleTest {
    @Test
    void radiusZeroProducesOnlyCenter() {
        assertThat(coordinates(MidpointCircle.generateCirclePoints(-2, 3, 0))).containsExactly(List.of(-2, 3));
    }

    @Test
    void radiusOneProducesEightSymmetricPointsIncludingDuplicatesAtAxes() {
        assertThat(coordinates(MidpointCircle.generateCirclePoints(0, 0, 1))).containsExactlyInAnyOrder(
            List.of(1, 1), List.of(-1, -1), List.of(-1, 1), List.of(1, -1),
            List.of(1, 0), List.of(-1, 0), List.of(0, 1), List.of(0, -1));
    }

    @Test
    void largerCirclePointsAreOnCircumferenceAndSymmetricAroundNegativeCenter() {
        List<int[]> points = MidpointCircle.generateCirclePoints(-3, -4, 3);
        Set<List<Integer>> coords = coordinates(points);

        assertThat(points).hasSize(24);
        assertThat(coords).contains(
            List.of(0, -4), List.of(-6, -4), List.of(-3, -1), List.of(-3, -7));
        assertThat(points).allSatisfy(point -> {
            int dx = point[0] + 3;
            int dy = point[1] + 4;
            assertThat(dx * dx + dy * dy).isBetween(8, 10);
        });
    }

    @Tag("suspected-bug")
    @Test
    void radiusOneShouldDrawOnlyTheFourCardinalLatticePoints() {
        assertThat(MidpointCircle.generateCirclePoints(0, 0, 1))
            .extracting(point -> List.of(point[0], point[1]))
            .containsExactlyInAnyOrder(
                List.of(1, 0), List.of(-1, 0), List.of(1, 0), List.of(-1, 0),
                List.of(0, 1), List.of(0, 1), List.of(0, -1), List.of(0, -1));
    }

    private static Set<List<Integer>> coordinates(List<int[]> points) {
        return points.stream().map(point -> List.of(point[0], point[1])).collect(Collectors.toSet());
    }
}
