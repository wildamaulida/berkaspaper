package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class SkylineAlgorithmTest {

    @Test
    void shouldRecognizeDominanceInEitherCoordinateAndIncomparability() {
        SkylineAlgorithm.Point northwest = new SkylineAlgorithm.Point(1, 4);
        SkylineAlgorithm.Point southeast = new SkylineAlgorithm.Point(2, 5);
        SkylineAlgorithm.Point sameXLower = new SkylineAlgorithm.Point(1, 3);

        assertThat(northwest.dominates(southeast)).isTrue();
        assertThat(sameXLower.dominates(northwest)).isTrue();
        assertThat(northwest.dominates(new SkylineAlgorithm.Point(0, 5))).isFalse();
    }

    @Test
    void shouldReturnSingletonAndRemoveDominatedPointFromTwoPointSkyline() {
        SkylineAlgorithm algorithm = new SkylineAlgorithm();
        SkylineAlgorithm.Point first = new SkylineAlgorithm.Point(1, 3);
        ArrayList<SkylineAlgorithm.Point> singleton = new ArrayList<>(List.of(first));
        ArrayList<SkylineAlgorithm.Point> dominatedPair = new ArrayList<>(List.of(first, new SkylineAlgorithm.Point(2, 4)));
        ArrayList<SkylineAlgorithm.Point> reverseDominatedPair =
            new ArrayList<>(List.of(new SkylineAlgorithm.Point(2, 4), first));
        ArrayList<SkylineAlgorithm.Point> incomparablePair =
            new ArrayList<>(List.of(first, new SkylineAlgorithm.Point(2, 2)));

        assertThat(algorithm.produceSubSkyLines(singleton)).containsExactly(first);
        assertThat(algorithm.produceSubSkyLines(dominatedPair)).containsExactly(first);
        assertThat(algorithm.produceSubSkyLines(reverseDominatedPair)).containsExactly(first);
        assertThat(algorithm.produceSubSkyLines(incomparablePair)).containsExactly(first, incomparablePair.get(1));
    }

    @Test
    void shouldMergeRecursiveHalvesIntoAnUndominatedSkyline() {
        SkylineAlgorithm algorithm = new SkylineAlgorithm();
        ArrayList<SkylineAlgorithm.Point> points = new ArrayList<>(List.of(
            new SkylineAlgorithm.Point(1, 9),
            new SkylineAlgorithm.Point(2, 5),
            new SkylineAlgorithm.Point(3, 2)
        ));

        assertThat(algorithm.produceSubSkyLines(points))
            .extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY)
            .containsExactly(
                org.assertj.core.groups.Tuple.tuple(1, 9),
                org.assertj.core.groups.Tuple.tuple(2, 5),
                org.assertj.core.groups.Tuple.tuple(3, 2)
            );
    }

    @Test
    void shouldPruneSameXPointsAndRightPointsDominatedByMinimumLeftY() {
        SkylineAlgorithm algorithm = new SkylineAlgorithm();
        ArrayList<SkylineAlgorithm.Point> left = new ArrayList<>(List.of(
            new SkylineAlgorithm.Point(1, 5),
            new SkylineAlgorithm.Point(1, 3),
            new SkylineAlgorithm.Point(2, 1)
        ));
        ArrayList<SkylineAlgorithm.Point> right = new ArrayList<>(List.of(
            new SkylineAlgorithm.Point(3, 4),
            new SkylineAlgorithm.Point(4, 1),
            new SkylineAlgorithm.Point(5, 0)
        ));

        assertThat(algorithm.produceFinalSkyLine(left, right))
            .extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY)
            .containsExactly(
                org.assertj.core.groups.Tuple.tuple(1, 3),
                org.assertj.core.groups.Tuple.tuple(2, 1),
                org.assertj.core.groups.Tuple.tuple(5, 0)
            );
    }

    @Test
    void shouldExposePointsAndCompareByX() {
        SkylineAlgorithm algorithm = new SkylineAlgorithm();
        SkylineAlgorithm.XComparator comparator = algorithm.new XComparator();

        assertThat(algorithm.getPoints()).isEmpty();
        assertThat(comparator.compare(new SkylineAlgorithm.Point(1, 9), new SkylineAlgorithm.Point(2, 0))).isNegative();
        assertThat(comparator.compare(new SkylineAlgorithm.Point(2, 0), new SkylineAlgorithm.Point(2, 8))).isZero();
        assertThat(comparator.compare(new SkylineAlgorithm.Point(3, 0), new SkylineAlgorithm.Point(2, 8))).isPositive();
    }
}
