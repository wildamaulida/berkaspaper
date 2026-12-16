package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class MidpointEllipseTest {
    @Test
    void bothZeroAxesProduceTheCenter() {
        List<int[]> points = MidpointEllipse.drawEllipse(-1, 4, 0, 0);

        assertThat(points).hasSize(1);
        assertThat(coordinates(points)).containsExactly(List.of(-1, 4));
    }

    @Test
    void degenerateEllipseAxesProduceCompleteLines() {
        List<int[]> verticalPoints = MidpointEllipse.drawEllipse(2, -1, 0, 2);
        List<int[]> horizontalPoints = MidpointEllipse.drawEllipse(-2, 3, 2, 0);

        assertThat(verticalPoints).hasSize(5);
        assertThat(coordinates(verticalPoints))
            .containsExactlyInAnyOrder(List.of(2, -3), List.of(2, -2), List.of(2, -1), List.of(2, 0), List.of(2, 1));
        assertThat(horizontalPoints).hasSize(5);
        assertThat(coordinates(horizontalPoints))
            .containsExactlyInAnyOrder(List.of(-4, 3), List.of(-3, 3), List.of(-2, 3), List.of(-1, 3), List.of(0, 3));
    }

    @Test
    void nonDegenerateEllipseHasSymmetricExtremaAndExpectedAxisBounds() {
        List<int[]> points = MidpointEllipse.drawEllipse(-1, 2, 3, 2);
        Set<List<Integer>> coords = coordinates(points);

        assertThat(coords).contains(
            List.of(2, 2), List.of(-4, 2), List.of(-1, 4), List.of(-1, 0));
        assertThat(points).allSatisfy(point -> {
            assertThat(point[0]).isBetween(-4, 2);
            assertThat(point[1]).isBetween(0, 4);
        });
    }

    @Test
    void smallEllipsesMatchHandCalculatedPointsAcrossBothDecisionRegions() {
        Set<List<Integer>> wideEllipse = Set.of(
            List.of(0, 2), List.of(0, -2),
            List.of(1, 2), List.of(-1, 2), List.of(1, -2), List.of(-1, -2),
            List.of(2, 1), List.of(-2, 1), List.of(2, -1), List.of(-2, -1),
            List.of(3, 0), List.of(-3, 0));
        Set<List<Integer>> tallEllipse = Set.of(
            List.of(0, 5), List.of(0, -5),
            List.of(1, 5), List.of(-1, 5), List.of(1, -5), List.of(-1, -5),
            List.of(2, 4), List.of(-2, 4), List.of(2, -4), List.of(-2, -4),
            List.of(2, 3), List.of(-2, 3), List.of(2, -3), List.of(-2, -3),
            List.of(3, 2), List.of(-3, 2), List.of(3, -2), List.of(-3, -2),
            List.of(3, 1), List.of(-3, 1), List.of(3, -1), List.of(-3, -1),
            List.of(3, 0), List.of(-3, 0));

        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 3, 2))).isEqualTo(wideEllipse);
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 3, 5))).isEqualTo(tallEllipse);
    }

    @Test
    void ellipsesWithDifferentAxisRatiosMatchHandCalculatedPoints() {
        Set<List<Integer>> tallerEllipse = Set.of(
            List.of(0, 5), List.of(0, -5),
            List.of(1, 5), List.of(-1, 5), List.of(1, -5), List.of(-1, -5),
            List.of(2, 4), List.of(-2, 4), List.of(2, -4), List.of(-2, -4),
            List.of(3, 3), List.of(-3, 3), List.of(3, -3), List.of(-3, -3),
            List.of(4, 2), List.of(-4, 2), List.of(4, -2), List.of(-4, -2),
            List.of(4, 1), List.of(-4, 1), List.of(4, -1), List.of(-4, -1),
            List.of(4, 0), List.of(-4, 0));
        Set<List<Integer>> widerEllipse = Set.of(
            List.of(0, 3), List.of(0, -3),
            List.of(1, 3), List.of(-1, 3), List.of(1, -3), List.of(-1, -3),
            List.of(2, 3), List.of(-2, 3), List.of(2, -3), List.of(-2, -3),
            List.of(3, 2), List.of(-3, 2), List.of(3, -2), List.of(-3, -2),
            List.of(4, 2), List.of(-4, 2), List.of(4, -2), List.of(-4, -2),
            List.of(5, 1), List.of(-5, 1), List.of(5, -1), List.of(-5, -1),
            List.of(5, 0), List.of(-5, 0));

        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 4, 5))).isEqualTo(tallerEllipse);
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 5, 3))).isEqualTo(widerEllipse);
    }

    @Test
    void narrowEllipsesMatchHandCalculatedPoints() {
        Set<List<Integer>> tallEllipse = Set.of(
            List.of(0, 4), List.of(0, -4),
            List.of(1, 3), List.of(-1, 3), List.of(1, -3), List.of(-1, -3),
            List.of(1, 2), List.of(-1, 2), List.of(1, -2), List.of(-1, -2),
            List.of(1, 1), List.of(-1, 1), List.of(1, -1), List.of(-1, -1),
            List.of(1, 0), List.of(-1, 0));
        Set<List<Integer>> wideEllipse = Set.of(
            List.of(0, 1), List.of(0, -1),
            List.of(1, 1), List.of(-1, 1), List.of(1, -1), List.of(-1, -1),
            List.of(2, 1), List.of(-2, 1), List.of(2, -1), List.of(-2, -1),
            List.of(3, 1), List.of(-3, 1), List.of(3, -1), List.of(-3, -1),
            List.of(4, 0), List.of(-4, 0));

        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 1, 4))).isEqualTo(tallEllipse);
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 4, 1))).isEqualTo(wideEllipse);
    }

    private static Set<List<Integer>> coordinates(List<int[]> points) {
        return points.stream().map(point -> List.of(point[0], point[1])).collect(Collectors.toSet());
    }
}
