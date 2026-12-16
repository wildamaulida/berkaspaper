package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.Test;

class BentleyOttmannTest {
    @Test
    void findsCrossingSegmentsAndIgnoresDisjointSegments() {
        List<BentleyOttmann.Segment> segments = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(-2, -2), new Point2D.Double(2, 2)),
            new BentleyOttmann.Segment(new Point2D.Double(-2, 2), new Point2D.Double(2, -2)),
            new BentleyOttmann.Segment(new Point2D.Double(5, 0), new Point2D.Double(6, 1)));

        assertThat(BentleyOttmann.findIntersections(segments)).containsExactly(new Point2D.Double(0, 0));
    }

    @Test
    void findsEndpointAndVerticalHorizontalIntersections() {
        List<BentleyOttmann.Segment> segments = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(-1, 0), new Point2D.Double(0, 0)),
            new BentleyOttmann.Segment(new Point2D.Double(0, 0), new Point2D.Double(0, 3)),
            new BentleyOttmann.Segment(new Point2D.Double(1, -1), new Point2D.Double(1, 2)),
            new BentleyOttmann.Segment(new Point2D.Double(-2, 1), new Point2D.Double(2, 1)));

        assertThat(BentleyOttmann.findIntersections(segments)).containsExactlyInAnyOrder(
            new Point2D.Double(0, 0), new Point2D.Double(0, 1), new Point2D.Double(1, 1));
    }

    @Test
    void findsTouchingCollinearSegmentsAndReturnsEmptyForNoSegments() {
        List<BentleyOttmann.Segment> touching = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(-2, -2), new Point2D.Double(0, 0)),
            new BentleyOttmann.Segment(new Point2D.Double(0, 0), new Point2D.Double(2, 2)));

        assertThat(BentleyOttmann.findIntersections(touching)).containsExactly(new Point2D.Double(0, 0));
        assertThat(BentleyOttmann.findIntersections(List.of())).isEmpty();
    }

    @Test
    void findsPartialCollinearOverlapAndIgnoresParallelDisjointSegments() {
        List<BentleyOttmann.Segment> overlapping = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(-3, -2), new Point2D.Double(3, 1)),
            new BentleyOttmann.Segment(new Point2D.Double(-1, -1), new Point2D.Double(5, 2)));
        List<BentleyOttmann.Segment> disjoint = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(-3, 0), new Point2D.Double(-1, 0)),
            new BentleyOttmann.Segment(new Point2D.Double(1, 0), new Point2D.Double(3, 0)),
            new BentleyOttmann.Segment(new Point2D.Double(0, 3), new Point2D.Double(2, 3)));

        assertThat(BentleyOttmann.findIntersections(overlapping)).containsExactlyInAnyOrder(
            new Point2D.Double(-1, -1), new Point2D.Double(3, 1));
        assertThat(BentleyOttmann.findIntersections(disjoint)).isEmpty();
    }

    @Test
    void detectsIntersectionsAtDegenerateSegmentAndAtSeveralSegmentsMeeting() {
        List<BentleyOttmann.Segment> segments = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(1, 1), new Point2D.Double(1, 1)),
            new BentleyOttmann.Segment(new Point2D.Double(-1, 1), new Point2D.Double(3, 1)),
            new BentleyOttmann.Segment(new Point2D.Double(1, -1), new Point2D.Double(1, 3)),
            new BentleyOttmann.Segment(new Point2D.Double(-1, -1), new Point2D.Double(3, 3)));

        assertThat(BentleyOttmann.findIntersections(segments)).containsExactly(new Point2D.Double(1, 1));
    }

    @Test
    void handlesReversedVerticalEndpointsAndContainedCollinearSegments() {
        List<BentleyOttmann.Segment> crossing = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(0, 3), new Point2D.Double(0, -3)),
            new BentleyOttmann.Segment(new Point2D.Double(-2, 0), new Point2D.Double(2, 0)));
        List<BentleyOttmann.Segment> contained = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(-4, 1), new Point2D.Double(4, 1)),
            new BentleyOttmann.Segment(new Point2D.Double(-2, 1), new Point2D.Double(2, 1)));
        List<BentleyOttmann.Segment> separatedExtensions = List.of(
            new BentleyOttmann.Segment(new Point2D.Double(0, 0), new Point2D.Double(1, 1)),
            new BentleyOttmann.Segment(new Point2D.Double(2, 0), new Point2D.Double(3, -1)));

        assertThat(BentleyOttmann.findIntersections(crossing)).containsExactly(new Point2D.Double(0, 0));
        assertThat(BentleyOttmann.findIntersections(contained)).containsExactlyInAnyOrder(
            new Point2D.Double(-2, 1), new Point2D.Double(2, 1));
        assertThat(BentleyOttmann.findIntersections(separatedExtensions)).isEmpty();
    }

    @Test
    void rejectsNullSegmentList() {
        assertThatIllegalArgumentException().isThrownBy(() -> BentleyOttmann.findIntersections(null));
    }

}
