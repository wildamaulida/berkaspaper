package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GrahamScanBehaviorTest {

    @Test
    void computesTriangleAndSquareHullsInCounterclockwiseOrder() {
        assertThat(hullOf(new Point(0, 0), new Point(2, 0), new Point(1, 2), new Point(1, 1)))
            .containsExactly(new Point(0, 0), new Point(2, 0), new Point(1, 2));
        assertThat(hullOf(new Point(0, 0), new Point(2, 0), new Point(2, 2), new Point(0, 2), new Point(1, 1)))
            .containsExactly(new Point(0, 0), new Point(2, 0), new Point(2, 2), new Point(0, 2));
    }

    @Test
    void supportsDuplicatePointsAndSingletonInputs() {
        assertThat(hullOf(new Point(1, 1), new Point(1, 1), new Point(1, 1))).containsExactly(new Point(1, 1));
        assertThat(hullOf(new Point(-2, 4))).containsExactly(new Point(-2, 4));
    }

    @Test
    @Tag("suspected-bug")
    void duplicatePivotWithOtherPointsShouldStillProduceAConvexHull() {
        assertThat(hullOf(new Point(0, 0), new Point(0, 0), new Point(2, 0), new Point(0, 2)))
            .containsExactly(new Point(0, 0), new Point(2, 0), new Point(0, 2));
    }

    @Test
    @Tag("suspected-bug")
    void duplicatePivotInCollinearInputShouldNotAppearTwiceInTheHull() {
        assertThat(hullOf(new Point(0, 0), new Point(0, 0), new Point(2, 0)))
            .containsExactly(new Point(0, 0), new Point(2, 0));
    }

    @Test
    @Tag("suspected-bug")
    void collinearPointsShouldRetainTheFarthestEndpoint() {
        assertThat(hullOf(new Point(0, 0), new Point(1, 0), new Point(2, 0)))
            .containsExactly(new Point(0, 0), new Point(2, 0));
    }

    private static List<Point> hullOf(Point... points) {
        return java.util.stream.StreamSupport.stream(new GrahamScan(points).hull().spliterator(), false).toList();
    }
}
