package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

class BentleyOttmannTest {
    private static BentleyOttmann.Segment segment(double x1, double y1, double x2, double y2) {
        return new BentleyOttmann.Segment(new Point2D.Double(x1, y1), new Point2D.Double(x2, y2));
    }

    @Test
    void rejectsNullSegmentList() {
        assertThatThrownBy(() -> BentleyOttmann.findIntersections(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void returnsNoIntersectionsForEmptyOrDisjointSegments() {
        assertThat(BentleyOttmann.findIntersections(List.of())).isEmpty();
        assertThat(BentleyOttmann.findIntersections(List.of(segment(0, 0, 2, 0), segment(0, 1, 2, 1)))).isEmpty();
    }

    @Test
    void findsCrossingAndEndpointIntersections() {
        assertThat(BentleyOttmann.findIntersections(List.of(segment(0, 0, 4, 4), segment(0, 4, 4, 0))))
            .containsExactly(new Point2D.Double(2, 2));
        assertThat(BentleyOttmann.findIntersections(List.of(segment(0, 0, 2, 0), segment(2, 0, 2, 3))))
            .containsExactly(new Point2D.Double(2, 0));
    }

    @Test
    void findsMultipleSegmentsMeetingAtSamePoint() {
        Set<Point2D.Double> intersections = BentleyOttmann.findIntersections(
            List.of(segment(0, 2, 4, 2), segment(2, 0, 2, 4), segment(0, 0, 4, 4)));
        assertThat(intersections).containsExactly(new Point2D.Double(2, 2));
    }

    @Test
    void reportsTheBoundaryOfCollinearOverlapAndOrdersReversedVerticalEndpoints() {
        assertThat(BentleyOttmann.findIntersections(List.of(segment(0, 0, 4, 0), segment(2, 0, 6, 0))))
            .contains(new Point2D.Double(2, 0));
        assertThat(BentleyOttmann.findIntersections(List.of(segment(3, 5, 3, -1), segment(1, 2, 5, 2))))
            .containsExactly(new Point2D.Double(3, 2));
    }

    @Test
    void ignoresNonIntersectingVerticalAndDiagonalSegments() {
        assertThat(BentleyOttmann.findIntersections(List.of(segment(2, 0, 2, 1), segment(0, 3, 4, 3)))).isEmpty();
        assertThat(BentleyOttmann.findIntersections(List.of(segment(0, 0, 2, 2), segment(3, 0, 4, 1)))).isEmpty();
        assertThat(BentleyOttmann.findIntersections(List.of(segment(0, 0, 4, 0), segment(0, 2, 4, 3)))).isEmpty();
    }

    @Test
    void reportsAZeroLengthSegmentTouchingAnotherSegment() {
        assertThat(BentleyOttmann.findIntersections(List.of(segment(1, 1, 1, 1), segment(0, 1, 2, 1))))
            .containsExactly(new Point2D.Double(1, 1));
    }
}
