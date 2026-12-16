package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

class GrahamScanTest {
    @Test
    void returnsTheCounterClockwiseHullForSquareWithInteriorPoint() {
        GrahamScan scan = new GrahamScan(
            new Point[] {new Point(2, 1), new Point(0, 0), new Point(2, 3), new Point(0, 3), new Point(3, 0), new Point(1, 1)});
        assertThat(scan.hull()).containsExactly(new Point(0, 0), new Point(3, 0), new Point(2, 3), new Point(0, 3));
    }

    @Test
    void retainsOnePointWhenAllInputsAreEqual() {
        assertThat(new GrahamScan(new Point[] {new Point(1, 2), new Point(1, 2)}).hull()).containsExactly(new Point(1, 2));
    }

    @Test
    @Tag("suspected-bug")
    void skipsDuplicatesOfThePivotBeforeBuildingTheHull() {
        assertThat(new GrahamScan(new Point[] {new Point(0, 0), new Point(0, 0), new Point(3, 0), new Point(0, 2)}).hull())
            .containsExactly(new Point(0, 0), new Point(3, 0), new Point(0, 2));
    }

    @Test
    @Tag("suspected-bug")
    void advancesPastCollinearPointsUntilTheFirstNoncollinearPoint() {
        assertThat(new GrahamScan(new Point[] {new Point(0, 0), new Point(2, 0), new Point(1, 0), new Point(0, 2)}).hull())
            .containsExactly(new Point(0, 0), new Point(2, 0), new Point(0, 2));
    }

    @Test
    @Tag("suspected-bug")
    void retainsFarthestEndpointForCollinearInput() {
        assertThat(new GrahamScan(new Point[] {new Point(0, 0), new Point(1, 0), new Point(2, 0)}).hull())
            .containsExactly(new Point(0, 0), new Point(2, 0));
    }
}
