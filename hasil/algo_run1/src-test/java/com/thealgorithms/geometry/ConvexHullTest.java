package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ConvexHullTest {
    @Test
    void recursiveHullKeepsExtremePointsInCounterClockwiseOrder() {
        List<Point> points = new ArrayList<>(List.of(
            new Point(1, 1), new Point(0, 0), new Point(2, 0), new Point(2, 2),
            new Point(0, 2), new Point(1, 0), new Point(1, 1)));

        assertThat(ConvexHull.convexHullRecursive(points)).containsExactly(
            new Point(0, 0), new Point(2, 0), new Point(2, 2), new Point(0, 2));
    }

    @Test
    void recursiveHullHandlesSmallAndCollinearInputs() {
        assertThat(ConvexHull.convexHullRecursive(new ArrayList<>(List.of(new Point(-2, 1), new Point(3, -1)))))
            .containsExactly(new Point(3, -1), new Point(-2, 1));
        assertThat(ConvexHull.convexHullRecursive(new ArrayList<>(List.of(
            new Point(-2, -2), new Point(0, 0), new Point(3, 3), new Point(1, 1)))))
            .containsExactly(new Point(-2, -2), new Point(3, 3));
    }

    @Test
    void bruteForceHullReturnsBoundaryOfTriangle() {
        assertThat(ConvexHull.convexHullBruteForce(List.of(
            new Point(-1, 0), new Point(2, 0), new Point(0, 2))))
            .containsExactly(new Point(-1, 0), new Point(2, 0), new Point(0, 2));
    }

    @Test
    void bruteForceHullHandlesCollinearAndNonSupportingPairs() {
        assertThat(ConvexHull.convexHullBruteForce(List.of(
            new Point(-2, 0), new Point(0, 0), new Point(2, 0))))
            .containsExactly(new Point(-2, 0), new Point(2, 0));
        assertThat(ConvexHull.convexHullBruteForce(List.of(
            new Point(-1, -1), new Point(1, -1), new Point(1, 1), new Point(-1, 1))))
            .containsExactly(new Point(-1, -1), new Point(1, -1), new Point(-1, 1), new Point(1, 1));
    }

    @Test
    void recursiveHullSortsAnIrregularNegativeCoordinatePolygon() {
        List<Point> points = new ArrayList<>(List.of(
            new Point(-4, -2), new Point(5, -1), new Point(3, 4), new Point(-2, 6), new Point(-5, 2)));

        assertThat(ConvexHull.convexHullRecursive(points)).containsExactly(
            new Point(-4, -2), new Point(5, -1), new Point(3, 4), new Point(-2, 6), new Point(-5, 2));
    }

    @Tag("suspected-bug")
    @Test
    void bruteForceHullShouldExcludeInteriorPoint() {
        assertThat(ConvexHull.convexHullBruteForce(List.of(
            new Point(-1, 0), new Point(2, 0), new Point(0, 2), new Point(0, 0))))
            .containsExactly(new Point(-1, 0), new Point(2, 0), new Point(0, 2));
    }
}
