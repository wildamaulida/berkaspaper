package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ConvexHullBehaviorTest {

    @Test
    void bruteForceHullReturnsTheVerticesInNaturalPointOrder() {
        List<Point> points = List.of(
            new Point(0, 0), new Point(2, 0), new Point(2, 2), new Point(0, 2), new Point(1, 1));

        assertThat(ConvexHull.convexHullBruteForce(points))
            .containsExactly(new Point(0, 0), new Point(2, 0), new Point(0, 2), new Point(2, 2));
    }

    @Test
    void recursiveHullReturnsCounterclockwiseVerticesAndIgnoresInteriorAndCollinearPoints() {
        List<Point> points = new ArrayList<>(List.of(
            new Point(0, 0), new Point(1, 0), new Point(2, 0), new Point(2, 2),
            new Point(0, 2), new Point(1, 1)));

        assertThat(ConvexHull.convexHullRecursive(points))
            .containsExactly(new Point(0, 0), new Point(2, 0), new Point(2, 2), new Point(0, 2));
    }

    @Test
    void recursiveHullHandlesEmptySingletonPairAndCollinearInputs() {
        assertThat(ConvexHull.convexHullRecursive(List.of())).isEmpty();
        assertThat(ConvexHull.convexHullRecursive(List.of(new Point(3, -1)))).containsExactly(new Point(3, -1));
        assertThat(ConvexHull.convexHullRecursive(List.of(new Point(2, 1), new Point(-1, 1))))
            .containsExactly(new Point(-1, 1), new Point(2, 1));
        assertThat(ConvexHull.convexHullRecursive(new ArrayList<>(List.of(new Point(0, 0), new Point(1, 1), new Point(2, 2)))))
            .containsExactly(new Point(0, 0), new Point(2, 2));
    }

    @Test
    void recursiveHullUsesTheLowestLeftmostPivotForAnAsymmetricHull() {
        List<Point> points = new ArrayList<>(List.of(
            new Point(-2, 1), new Point(1, -2), new Point(4, 0), new Point(2, 4), new Point(-1, 3), new Point(1, 1)));

        assertThat(ConvexHull.convexHullRecursive(points))
            .containsExactly(new Point(1, -2), new Point(4, 0), new Point(2, 4), new Point(-1, 3), new Point(-2, 1));
    }

    @Test
    void recursiveHullDropsIntermediatePointsOnTheBottomBoundary() {
        List<Point> points = new ArrayList<>(List.of(
            new Point(0, 0), new Point(2, 0), new Point(4, 0), new Point(4, 3), new Point(0, 3)));

        assertThat(ConvexHull.convexHullRecursive(points))
            .containsExactly(new Point(0, 0), new Point(4, 0), new Point(4, 3), new Point(0, 3));
    }

    @Test
    void recursiveHullFindsTheLeftmostPointWhenTheInitialHullPointSharesItsY() {
        List<Point> points = new ArrayList<>(List.of(
            new Point(-2, 0), new Point(0, 0), new Point(0, 2), new Point(-2, 2)));

        assertThat(ConvexHull.convexHullRecursive(points))
            .containsExactly(new Point(-2, 0), new Point(0, 0), new Point(0, 2), new Point(-2, 2));
    }

    @Test
    @Tag("suspected-bug")
    void bruteForceHullShouldRetainASingleInputPoint() {
        assertThat(ConvexHull.convexHullBruteForce(List.of(new Point(3, -1)))).containsExactly(new Point(3, -1));
    }
}
