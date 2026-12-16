package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;

final class LineIntersectionTest {
    @Test
    void shouldFindCrossingsInEitherEndpointOrderAndFractionalCoordinates() {
        Point startA = new Point(0, 0);
        Point endA = new Point(4, 4);
        Point startB = new Point(0, 4);
        Point endB = new Point(4, 0);

        assertThat(LineIntersection.intersects(startA, endA, startB, endB)).isTrue();
        assertThat(LineIntersection.intersectionPoint(startA, endA, startB, endB))
            .contains(new Point2D.Double(2, 2));
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), new Point(3, 0), new Point(1, -1), new Point(2, 1)))
            .contains(new Point2D.Double(1.5, 0));
    }

    @Test
    void shouldHandleEndpointTouchCollinearityAndSeparatedSegments() {
        Point p = new Point(0, 0);
        Point q = new Point(4, 0);
        assertThat(LineIntersection.intersects(p, q, q, new Point(4, 3))).isTrue();
        assertThat(LineIntersection.intersectionPoint(p, q, q, new Point(4, 3)))
            .contains(new Point2D.Double(4, 0));
        assertThat(LineIntersection.intersects(p, q, new Point(2, 0), new Point(6, 0))).isTrue();
        assertThat(LineIntersection.intersectionPoint(p, q, new Point(2, 0), new Point(6, 0))).isEmpty();
        assertThat(LineIntersection.intersects(p, q, new Point(5, 1), new Point(7, 1))).isFalse();
        assertThat(LineIntersection.intersectionPoint(p, q, new Point(5, 1), new Point(7, 1))).isEmpty();
        assertThat(LineIntersection.intersectionPoint(p, new Point(0, 0), p, new Point(0, 0)))
            .contains(new Point2D.Double(0, 0));
    }

    @Test
    void shouldRejectNullEndpointsByFailingFastAtTheirUse() {
        assertThatThrownBy(() -> LineIntersection.intersects(null, new Point(1, 0), new Point(0, 1), new Point(1, 1)))
            .isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> LineIntersection.intersectionPoint(new Point(0, 0), null, new Point(0, 1), new Point(1, 1)))
            .isInstanceOf(NullPointerException.class);
    }
}
