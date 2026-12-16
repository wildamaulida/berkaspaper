package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class BentleyOttmannBehaviorTest {

    @Test
    void emptyInputHasNoIntersectionsAndNullInputIsRejected() {
        assertThat(BentleyOttmann.findIntersections(List.of())).isEmpty();
        assertThatThrownBy(() -> BentleyOttmann.findIntersections(null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void findsTheCoordinateWhereTwoDiagonalSegmentsCross() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 4, 4),
            segment(0, 4, 4, 0))))
            .containsExactly(new Point2D.Double(2, 2));
    }

    @Test
    void ignoresSeparatedParallelSegmentsAndFindsTouchingEndpoints() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 3, 0),
            segment(0, 2, 3, 2))))
            .isEmpty();
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 2, 0),
            segment(2, 0, 2, 3))))
            .containsExactly(new Point2D.Double(2, 0));
    }

    @Test
    void reportsTheBoundaryOfCollinearOverlapOnce() {
        Set<Point2D.Double> intersections = BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 4, 0),
            segment(2, 0, 6, 0)));

        assertThat(intersections).containsExactlyInAnyOrder(new Point2D.Double(2, 0), new Point2D.Double(4, 0));
    }

    @Test
    void findsIntersectionsWithReversedEndpointsAndVerticalSegments() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(4, 0, 0, 0),
            segment(2, -2, 2, 2),
            segment(3, -1, 3, 1))))
            .containsExactlyInAnyOrder(new Point2D.Double(2, 0), new Point2D.Double(3, 0));
    }

    @Test
    void doesNotReportInfiniteLineCrossingsOutsideEitherSegment() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 4, 0),
            segment(1, 1, 2, 2))))
            .isEmpty();
    }

    @Test
    void combinesSeveralSegmentsMeetingAtOneInteriorPoint() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 4, 4),
            segment(0, 4, 4, 0),
            segment(0, 2, 4, 2))))
            .containsExactly(new Point2D.Double(2, 2));
    }

    @Test
    void ignoresSeparatedCollinearSegments() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 2, 0),
            segment(4, 0, 6, 0))))
            .isEmpty();
    }

    @Test
    void reportsBothOverlapBoundariesWhenOneCollinearSegmentContainsAnother() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 6, 0),
            segment(2, 0, 4, 0))))
            .containsExactlyInAnyOrder(new Point2D.Double(2, 0), new Point2D.Double(4, 0));
    }

    @Test
    void reportsACollinearEndpointTouchOnlyOnce() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 2, 0),
            segment(2, 0, 4, 0))))
            .containsExactly(new Point2D.Double(2, 0));
    }

    @Test
    void discoversCrossingNeighborsAfterAnInterveningSegmentEnds() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 4, 4),
            segment(0, 4, 4, 0),
            segment(0, 2, 1, 2))))
            .containsExactly(new Point2D.Double(2, 2));
    }

    @Test
    void discoversIntersectionWithTheRightNeighborWhenSegmentStartsBetweenNeighbors() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(0, -2, 4, -2),
            segment(0, 5, 4, 1),
            segment(1, 0, 4, 3))))
            .containsExactly(new Point2D.Double(3, 2));
    }

    @Test
    void segmentDescriptionIncludesItsIdAndFormattedEndpoints() {
        BentleyOttmann.Segment segment = segment(1.25, 2, 3, 4);

        assertThat(segment.toString())
            .isEqualTo(String.format("S%d[(%.2f, %.2f), (%.2f, %.2f)]",
                segment.id, segment.p1.x, segment.p1.y, segment.p2.x, segment.p2.y));
    }

    @Test
    void treatsAZeroLengthSegmentAsAPointThatCanTouchAnotherSegment() {
        assertThat(BentleyOttmann.findIntersections(List.of(
            segment(2, 0, 2, 0),
            segment(0, 0, 4, 0))))
            .containsExactly(new Point2D.Double(2, 0));
    }

    private static BentleyOttmann.Segment segment(double x1, double y1, double x2, double y2) {
        return new BentleyOttmann.Segment(new Point2D.Double(x1, y1), new Point2D.Double(x2, y2));
    }
}
