package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SkylineAlgorithmBehaviorTest {

    @Test
    void startsWithAnEmptyPointCollectionAndExposesAddedPoints() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();
        assertThat(skyline.getPoints()).isEmpty();
        SkylineAlgorithm.Point point = point(2, 3);
        skyline.getPoints().add(point);
        assertThat(skyline.getPoints()).containsExactly(point);
    }

    @Test
    void dominanceRequiresAnImprovementInAtLeastOneCoordinate() {
        assertThat(point(1, 2).dominates(point(2, 2))).isTrue();
        assertThat(point(1, 2).dominates(point(1, 3))).isTrue();
        assertThat(point(1, 2).dominates(point(2, 1))).isFalse();
        assertThat(point(1, 2).dominates(point(1, 2))).isFalse();
    }

    @Test
    void reducesDominatedPairsAndKeepsNondominatedPairs() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();
        ArrayList<SkylineAlgorithm.Point> dominated = points(point(1, 1), point(2, 2));
        assertPoints(skyline.produceSubSkyLines(dominated), new int[][] {{1, 1}});

        ArrayList<SkylineAlgorithm.Point> nondominated = points(point(1, 3), point(2, 2));
        assertPoints(skyline.produceSubSkyLines(nondominated), new int[][] {{1, 3}, {2, 2}});
        assertPoints(skyline.produceSubSkyLines(points(point(5, 4))), new int[][] {{5, 4}});
    }

    @Test
    void mergesSubSkylinesAndRemovesDominatedEqualXAndRightSidePoints() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();
        ArrayList<SkylineAlgorithm.Point> sorted = points(
            point(1, 6), point(1, 3), point(2, 2), point(3, 5), point(4, 1));
        assertPoints(skyline.produceSubSkyLines(sorted), new int[][] {{1, 3}, {2, 2}, {4, 1}});

        ArrayList<SkylineAlgorithm.Point> left = points(point(1, 5), point(2, 4));
        ArrayList<SkylineAlgorithm.Point> right = points(point(3, 6), point(4, 2));
        assertPoints(skyline.produceFinalSkyLine(left, right), new int[][] {{1, 5}, {2, 4}, {4, 2}});
    }

    @Test
    void comparesPointXCoordinates() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();
        SkylineAlgorithm.XComparator comparator = skyline.new XComparator();
        assertThat(comparator.compare(point(1, 0), point(2, 0))).isNegative();
        assertThat(comparator.compare(point(2, 0), point(1, 0))).isPositive();
        assertThat(comparator.compare(point(2, 0), point(2, 9))).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void returnsAnEmptySkylineForAnEmptyInput() {
        assertThat(new SkylineAlgorithm().produceSubSkyLines(new ArrayList<>())).isEmpty();
    }

    private static ArrayList<SkylineAlgorithm.Point> points(SkylineAlgorithm.Point... points) {
        return new ArrayList<>(List.of(points));
    }

    private static SkylineAlgorithm.Point point(int x, int y) {
        return new SkylineAlgorithm.Point(x, y);
    }

    private static void assertPoints(List<SkylineAlgorithm.Point> actual, int[][] expected) {
        assertThat(actual).hasSize(expected.length);
        for (int i = 0; i < expected.length; i++) {
            assertThat(actual.get(i).getX()).isEqualTo(expected[i][0]);
            assertThat(actual.get(i).getY()).isEqualTo(expected[i][1]);
        }
    }
}
