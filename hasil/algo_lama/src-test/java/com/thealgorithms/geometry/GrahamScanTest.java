package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class GrahamScanTest {
    @Test
    @Tag("suspected-bug")
    void shouldBuildCounterClockwiseHullAndDiscardInteriorPoints() {
        GrahamScan scan = new GrahamScan(new Point[] {
            new Point(2, 2), new Point(0, 0), new Point(4, 0), new Point(4, 4),
            new Point(0, 4), new Point(1, 1), new Point(0, 0)
        });

        assertThat(scan.hull())
            .containsExactly(new Point(0, 0), new Point(4, 0), new Point(4, 4), new Point(0, 4));
    }

    @Test
    void shouldHandleDuplicatePointsAndCharacterizeCollinearInput() {
        assertThat(new GrahamScan(new Point[] {new Point(7, -2)}).hull()).containsExactly(new Point(7, -2));
        assertThat(new GrahamScan(new Point[] {new Point(1, 1), new Point(1, 1)}).hull())
            .containsExactly(new Point(1, 1));
        assertThat(new GrahamScan(new Point[] {
            new Point(0, 0), new Point(1, 0), new Point(2, 0), new Point(3, 0)
        }).hull()).containsExactly(new Point(0, 0), new Point(1, 0));
        assertThat(new GrahamScan(new Point[] {new Point(0, 0), new Point(4, 0), new Point(0, 4)}).hull())
            .containsExactly(new Point(0, 0), new Point(4, 0), new Point(0, 4));
    }

    @Test
    @Tag("suspected-bug")
    void shouldKeepTheFarthestEndpointForCollinearPoints() {
        assertThat(new GrahamScan(new Point[] {
            new Point(0, 0), new Point(1, 0), new Point(2, 0), new Point(3, 0)
        }).hull()).containsExactly(new Point(0, 0), new Point(3, 0));
    }

    @Test
    void shouldReturnAnIndependentHullSnapshotAndExposeConstructorPreconditions() {
        GrahamScan scan = new GrahamScan(new Point[] {new Point(0, 0), new Point(1, 0), new Point(0, 1)});
        List<Point> snapshot = (List<Point>) scan.hull();
        snapshot.clear();
        assertThat(scan.hull()).hasSize(3);

        assertThatThrownBy(() -> new GrahamScan(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> new GrahamScan(new Point[0])).isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}
