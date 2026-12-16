package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class BentleyOttmannTest {
    @Test
    void shouldFindCrossingEndpointAndCollinearTouchIntersections() {
        List<BentleyOttmann.Segment> segments = List.of(
            segment(0, 0, 4, 4),
            segment(0, 4, 4, 0),
            segment(4, 4, 5, 6),
            segment(4, 4, 6, 4)
        );

        assertThat(BentleyOttmann.findIntersections(segments))
            .containsExactly(new Point2D.Double(2, 2), new Point2D.Double(4, 4));
    }

    @Test
    void shouldCharacterizeCollinearOverlapAndIgnoreDisjointSegments() {
        Set<Point2D.Double> intersections = BentleyOttmann.findIntersections(List.of(
            segment(0, 0, 4, 0),
            segment(2, 0, 6, 0),
            segment(0, 3, 4, 3),
            segment(10, 10, 10, 10)
        ));

        assertThat(intersections).containsExactly(new Point2D.Double(2, 0), new Point2D.Double(4, 0));
        assertThat(BentleyOttmann.findIntersections(List.of())).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldReportOnlyTheSharedPointForPartiallyOverlappingSegments() {
        assertThat(BentleyOttmann.findIntersections(List.of(segment(0, 0, 4, 0), segment(2, 0, 6, 0))))
            .containsExactly(new Point2D.Double(2, 0));
    }

    @Test
    void shouldExposeSegmentGeometryAndRejectInvalidInput() {
        BentleyOttmann.Segment segment = segment(3, 4, 1, 0);
        assertThat(segment.getY(2)).isEqualTo(2.0);
        assertThat(segment.leftPoint()).isEqualTo(new Point2D.Double(1, 0));
        assertThat(segment.rightPoint()).isEqualTo(new Point2D.Double(3, 4));
        assertThat(segment.toString()).contains("[(3.00, 4.00), (1.00, 0.00)]");
        assertThat(segment(2, 1, 2, 5).getY(2)).isEqualTo(3.0);
        assertThatThrownBy(() -> BentleyOttmann.findIntersections(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Segment list must not be null");
        assertThatThrownBy(() -> BentleyOttmann.findIntersections(java.util.Collections.singletonList(null)))
            .isInstanceOf(NullPointerException.class);
    }

    private static BentleyOttmann.Segment segment(double x1, double y1, double x2, double y2) {
        return new BentleyOttmann.Segment(new Point2D.Double(x1, y1), new Point2D.Double(x2, y2));
    }
}
