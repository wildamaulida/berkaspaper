package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;

class LineIntersectionBehaviorTest {

    @Test
    void detectsHorizontalVerticalAndDiagonalCrossingsAndReturnsTheirCoordinates() {
        assertCrossing(new Point(-2, 1), new Point(4, 1), new Point(2, -3), new Point(2, 5), 2, 1);
        assertCrossing(new Point(-2, -2), new Point(4, 4), new Point(-2, 4), new Point(4, -2), 1, 1);
    }

    @Test
    void rejectsSeparatedSegmentsAndCollinearDisjointSegments() {
        Point a = new Point(0, 0);
        Point b = new Point(2, 0);
        Point c = new Point(3, 0);
        Point d = new Point(5, 0);

        assertThat(LineIntersection.intersects(a, b, c, d)).isFalse();
        assertThat(LineIntersection.intersectionPoint(a, b, c, d)).isEmpty();
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(1, 0), new Point(2, -1), new Point(2, 1))).isFalse();
    }

    @Test
    void includesEndpointContactsAndCollinearOverlapsButOnlyReturnsUniqueSharedEndpoints() {
        Point shared = new Point(2, 0);
        assertThat(LineIntersection.intersects(new Point(0, 0), shared, shared, new Point(2, 3))).isTrue();
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), shared, shared, new Point(2, 3)))
            .contains(new Point2D.Double(2, 0));

        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(6, 0))).isTrue();
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(6, 0)))
            .isEmpty();
        assertThat(LineIntersection.intersectionPoint(new Point(0, 0), new Point(4, 0), new Point(4, 0), new Point(6, 0)))
            .contains(new Point2D.Double(4, 0));
    }

    @Test
    void recognizesEitherEndpointAsTheUniqueIntersectionPoint() {
        assertThat(LineIntersection.intersectionPoint(
            new Point(2, 0), new Point(4, 0), new Point(0, 0), new Point(2, 0)))
            .contains(new Point2D.Double(2, 0));
        assertThat(LineIntersection.intersectionPoint(
            new Point(0, 0), new Point(2, 0), new Point(4, 0), new Point(2, 0)))
            .contains(new Point2D.Double(2, 0));
        assertThat(LineIntersection.intersectionPoint(
            new Point(2, 0), new Point(4, 0), new Point(2, 0), new Point(6, 0)))
            .contains(new Point2D.Double(2, 0));
        assertThat(LineIntersection.intersects(
            new Point(0, 0), new Point(4, 0), new Point(2, 1), new Point(2, 0)))
            .isTrue();
        assertThat(LineIntersection.intersects(
            new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(2, 1)))
            .isTrue();
    }

    @Test
    void includesDegeneratePointSegmentsOnlyWhenTheyLieOnTheOtherSegment() {
        assertThat(LineIntersection.intersects(
            new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(2, 0)))
            .isTrue();
        assertThat(LineIntersection.intersectionPoint(
            new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(2, 0)))
            .isEmpty();
        assertThat(LineIntersection.intersects(
            new Point(0, 0), new Point(4, 0), new Point(5, 0), new Point(5, 0)))
            .isFalse();
    }

    @Test
    void handlesCollinearBoundaryPointsAndVerticalSeparation() {
        assertThat(LineIntersection.intersects(
            new Point(0, 0), new Point(2, 0), new Point(-1, 0), new Point(3, 0)))
            .isTrue();
        assertThat(LineIntersection.intersects(
            new Point(0, 0), new Point(0, 2), new Point(0, 3), new Point(0, 4)))
            .isFalse();
    }

    private static void assertCrossing(Point p1, Point p2, Point q1, Point q2, double expectedX, double expectedY) {
        assertThat(LineIntersection.intersects(p1, p2, q1, q2)).isTrue();
        assertThat(LineIntersection.intersectionPoint(p1, p2, q1, q2))
            .contains(new Point2D.Double(expectedX, expectedY));
    }
}
