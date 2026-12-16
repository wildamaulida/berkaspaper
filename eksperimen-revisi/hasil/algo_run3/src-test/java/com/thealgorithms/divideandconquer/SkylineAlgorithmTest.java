package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import java.util.ArrayList;
import java.util.Comparator;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SkylineAlgorithmTest {
    @Test
    void producesSkylineAfterRemovingDominatedPoints() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();
        ArrayList<SkylineAlgorithm.Point> points = points(1, 8, 2, 5, 3, 7, 4, 2);

        assertThat(skyline.produceSubSkyLines(points)).extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY)
            .containsExactly(tuple(1, 8), tuple(2, 5), tuple(4, 2));
    }

    @Test
    void handlesSingletonAndDirectCombination() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();
        ArrayList<SkylineAlgorithm.Point> singleton = points(1, 1);
        assertThat(skyline.produceSubSkyLines(singleton)).containsExactlyElementsOf(singleton);

        ArrayList<SkylineAlgorithm.Point> left = points(1, 1);
        ArrayList<SkylineAlgorithm.Point> right = points(2, 2, 3, 0);
        assertThat(skyline.produceFinalSkyLine(left, right)).extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY)
            .containsExactly(tuple(1, 1), tuple(3, 0));

        ArrayList<SkylineAlgorithm.Point> descendingLeft = points(1, 3, 2, 1);
        ArrayList<SkylineAlgorithm.Point> lowRight = points(3, 0);
        assertThat(skyline.produceFinalSkyLine(descendingLeft, lowRight))
            .extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY).containsExactly(tuple(1, 3), tuple(2, 1), tuple(3, 0));

        ArrayList<SkylineAlgorithm.Point> duplicateXLeft = points(1, 8, 1, 3, 2, 1);
        assertThat(skyline.produceFinalSkyLine(duplicateXLeft, new ArrayList<>()))
            .extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY).containsExactly(tuple(1, 3), tuple(2, 1));
    }

    @Test
    void removesEitherDominatedPointFromTwoPointInputs() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();

        assertThat(skyline.produceSubSkyLines(points(1, 1, 2, 2))).extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY)
            .containsExactly(tuple(1, 1));
        assertThat(skyline.produceSubSkyLines(points(1, 3, 1, 2))).extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY)
            .containsExactly(tuple(1, 2));
    }

    @Test
    @Tag("suspected-bug")
    void removesDominatedPointsWithEqualXCoordinatesAcrossUnevenSplit() {
        assertThat(new SkylineAlgorithm().produceSubSkyLines(points(1, 8, 1, 3, 2, 2)))
            .extracting(SkylineAlgorithm.Point::getX, SkylineAlgorithm.Point::getY).containsExactly(tuple(1, 3), tuple(2, 2));
    }

    @Test
    void exposesPointsAndPointDominanceAndSortsByX() {
        SkylineAlgorithm skyline = new SkylineAlgorithm();
        SkylineAlgorithm.Point earlier = new SkylineAlgorithm.Point(1, 3);
        SkylineAlgorithm.Point dominated = new SkylineAlgorithm.Point(2, 4);
        SkylineAlgorithm.Point incomparable = new SkylineAlgorithm.Point(0, 5);

        assertThat(earlier.dominates(dominated)).isTrue();
        assertThat(dominated.dominates(earlier)).isFalse();
        assertThat(earlier.dominates(incomparable)).isFalse();
        assertThat(new SkylineAlgorithm.Point(1, 2).dominates(earlier)).isTrue();
        assertThat(skyline.getPoints()).isEmpty();
        assertThat(skyline.new XComparator().compare(earlier, dominated)).isNegative();
    }

    @Test
    @Tag("suspected-bug")
    void handlesAnEmptyPointSet() {
        assertThat(new SkylineAlgorithm().produceSubSkyLines(new ArrayList<>())).isEmpty();
    }

    private ArrayList<SkylineAlgorithm.Point> points(int... coordinates) {
        ArrayList<SkylineAlgorithm.Point> points = new ArrayList<>();
        for (int i = 0; i < coordinates.length; i += 2) {
            points.add(new SkylineAlgorithm.Point(coordinates[i], coordinates[i + 1]));
        }
        points.sort(Comparator.comparingInt(SkylineAlgorithm.Point::getX));
        return points;
    }
}
