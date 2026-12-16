package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

final class SkylineAlgorithmTest {
    @Test
    void shouldReturnAllAndOnlyNondominatedPoints() {
        List<SkylineAlgorithm.Point> input = points(new int[][] {{1, 8}, {2, 6}, {3, 7}, {4, 4}, {5, 5}, {6, 2}});
        List<String> expected = List.of("(1,8)", "(2,6)", "(4,4)", "(6,2)");

        ArrayList<SkylineAlgorithm.Point> actual = new SkylineAlgorithm().produceSubSkyLines(new ArrayList<>(input));

        assertThat(coordinates(actual)).containsExactlyElementsOf(expected);
    }

    @Test
    void shouldHandleSingletonAndDominanceBoundaries() {
        SkylineAlgorithm algorithm = new SkylineAlgorithm();
        SkylineAlgorithm.Point westLower = new SkylineAlgorithm.Point(1, 3);
        SkylineAlgorithm.Point eastHigher = new SkylineAlgorithm.Point(2, 4);
        SkylineAlgorithm.Point sameXHigher = new SkylineAlgorithm.Point(1, 4);
        SkylineAlgorithm.Point equal = new SkylineAlgorithm.Point(1, 3);

        assertThat(westLower.dominates(eastHigher)).isTrue();
        assertThat(westLower.dominates(sameXHigher)).isTrue();
        assertThat(westLower.dominates(equal)).isFalse();
        assertThat(coordinates(algorithm.produceSubSkyLines(new ArrayList<>(List.of(westLower)))))
            .containsExactly("(1,3)");
        assertThat(coordinates(algorithm.produceSubSkyLines(new ArrayList<>(List.of(eastHigher, westLower)))))
            .containsExactly("(1,3)");
    }

    @Test
    void shouldSortPointsWithTheXAxisComparator() {
        SkylineAlgorithm algorithm = new SkylineAlgorithm();
        ArrayList<SkylineAlgorithm.Point> points = new ArrayList<>(points(new int[][] {{3, 0}, {-2, 0}, {1, 0}}));

        points.sort(algorithm.new XComparator());

        assertThat(points.stream().map(SkylineAlgorithm.Point::getX)).containsExactly(-2, 1, 3);
    }

    private static List<SkylineAlgorithm.Point> points(int[][] coordinates) {
        List<SkylineAlgorithm.Point> result = new ArrayList<>();
        for (int[] coordinate : coordinates) {
            result.add(new SkylineAlgorithm.Point(coordinate[0], coordinate[1]));
        }
        return result;
    }

    private static List<String> coordinates(List<SkylineAlgorithm.Point> points) {
        return points.stream().map(point -> "(" + point.getX() + "," + point.getY() + ")").toList();
    }
}
