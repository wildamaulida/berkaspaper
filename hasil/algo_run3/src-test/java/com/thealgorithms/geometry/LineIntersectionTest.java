package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;

class LineIntersectionTest {
    @Test
    void detectsProperCrossingsAndComputesTheirExactPoint() {
        Point first = new Point(0, 0);
        Point second = new Point(4, 4);
        Point third = new Point(0, 4);
        Point fourth = new Point(4, 0);
        assertThat(LineIntersection.intersects(first, second, third, fourth)).isTrue();
        assertThat(LineIntersection.intersectionPoint(first, second, third, fourth))
            .contains(new Point2D.Double(2, 2));
    }

    @Test
    void includesEndpointContactsButDoesNotInventPointsForParallelOverlap() {
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(2, 0), new Point(2, 0), new Point(2, 3))).isTrue();
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), new Point(2, 0), new Point(2, 0), new Point(2, 3)))
            .contains(new Point2D.Double(2, 0));
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(6, 0))).isTrue();
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(6, 0))).isEmpty();
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(1, 0), new Point(2, 0), new Point(3, 0))).isFalse();
    }

    @Test
    void returnsEmptyForSegmentsThatDoNotMeet() {
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), new Point(1, 0), new Point(2, -1), new Point(2, 1))).isEmpty();
    }

    @Test
    void returnsSharedEndpointsForCollinearSegmentsThatTouch() {
        assertSharedEndpoint(new Point(0, 0), new Point(2, 0), new Point(0, 0), new Point(-1, 0), 0);
        assertSharedEndpoint(new Point(0, 0), new Point(2, 0), new Point(-1, 0), new Point(0, 0), 0);
        assertSharedEndpoint(new Point(0, 0), new Point(2, 0), new Point(2, 0), new Point(3, 0), 2);
        assertSharedEndpoint(new Point(0, 0), new Point(2, 0), new Point(3, 0), new Point(2, 0), 2);
    }

    @Test
    void detectsCollinearContainmentWithoutClaimingAUniqueIntersectionPoint() {
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(2, 0), new Point(-1, 0), new Point(3, 0))).isTrue();
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), new Point(2, 0), new Point(-1, 0), new Point(3, 0))).isEmpty();
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(2, 0), new Point(1, 0), new Point(3, 0))).isTrue();
    }

    @Test
    void handlesVerticalCollinearOverlapAndDisjointness() {
        assertThat(LineIntersection.intersects(new Point(1, -2), new Point(1, 2), new Point(1, 0), new Point(1, 4))).isTrue();
        assertThat(LineIntersection.intersectionPoint(new Point(1, -2), new Point(1, 2), new Point(1, 0), new Point(1, 4))).isEmpty();
        assertThat(LineIntersection.intersects(new Point(1, -2), new Point(1, 0), new Point(1, 1), new Point(1, 4))).isFalse();
    }

    private static void assertSharedEndpoint(Point p1, Point p2, Point q1, Point q2, int x) {
        assertThat(LineIntersection.intersectionPoint(p1, p2, q1, q2)).contains(new Point2D.Double(x, 0));
    }
}
