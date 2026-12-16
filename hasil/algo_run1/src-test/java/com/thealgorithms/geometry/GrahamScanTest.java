package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class GrahamScanTest {
    @Test
    void hullOmitsInteriorAndCollinearEdgePoints() {
        Point[] points = {
            new Point(0, 0), new Point(2, 0), new Point(2, 2), new Point(0, 2)
        };

        assertThat(new GrahamScan(points).hull()).containsExactly(
            new Point(0, 0), new Point(2, 0), new Point(2, 2), new Point(0, 2));
    }

    @Test
    void hullHandlesAllEqualAndAllCollinearPoints() {
        assertThat(new GrahamScan(new Point[] {new Point(-1, 4), new Point(-1, 4), new Point(-1, 4)}).hull())
            .containsExactly(new Point(-1, 4));
        assertThat(new GrahamScan(new Point[] {
            new Point(-2, -2), new Point(0, 0), new Point(3, 3), new Point(1, 1)
        }).hull()).containsExactly(new Point(-2, -2), new Point(3, 3));
    }

    @Test
    void hullIsIterableForATriangle() {
        Iterable<Point> hull = new GrahamScan(new Point[] {
            new Point(-1, 0), new Point(1, 0), new Point(0, 1)
        }).hull();

        assertThat(hull).isInstanceOf(List.class).containsExactly(new Point(-1, 0), new Point(1, 0), new Point(0, 1));
    }

    @Tag("suspected-bug")
    @Test
    void hullShouldKeepExtremeVerticesAndExcludeInteriorPoint() {
        assertThat(new GrahamScan(new Point[] {
            new Point(-1, 0), new Point(1, 0), new Point(0, 1), new Point(0, 0)
        }).hull()).containsExactly(new Point(-1, 0), new Point(1, 0), new Point(0, 1));
    }
}
