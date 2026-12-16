package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;

class LineIntersectionTest {
    @Test
    void detectsProperCrossingsAndComputesIntersection() {
        Point first = new Point(-2, -1);
        Point second = new Point(2, 3);
        Point third = new Point(-2, 3);
        Point fourth = new Point(2, -1);

        assertThat(LineIntersection.intersects(first, second, third, fourth)).isTrue();
        assertThat(LineIntersection.intersectionPoint(first, second, third, fourth))
            .contains(new Point2D.Double(0, 1));
    }

    @Test
    void handlesEndpointTouchAndCollinearOverlap() {
        assertThat(LineIntersection.intersects(new Point(-2, 0), new Point(0, 0), new Point(0, 0), new Point(0, 3)))
            .isTrue();
        assertThat(LineIntersection.intersectionPoint(
            new Point(-2, 0), new Point(0, 0), new Point(0, 0), new Point(0, 3)))
            .contains(new Point2D.Double(0, 0));
        assertThat(LineIntersection.intersects(new Point(-2, 1), new Point(3, 1), new Point(0, 1), new Point(4, 1)))
            .isTrue();
        assertThat(LineIntersection.intersectionPoint(
            new Point(-2, 1), new Point(3, 1), new Point(0, 1), new Point(4, 1))).isEmpty();
    }

    @Test
    void rejectsDisjointAndParallelSegments() {
        assertThat(LineIntersection.intersects(new Point(-2, 0), new Point(2, 0), new Point(-2, 1), new Point(2, 1)))
            .isFalse();
        assertThat(LineIntersection.intersectionPoint(
            new Point(-2, 0), new Point(2, 0), new Point(-2, 1), new Point(2, 1))).isEmpty();
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(1, 1), new Point(2, 2), new Point(3, 3)))
            .isFalse();
    }

    @Test
    void handlesEachOrientationEndpointAndSharedStartingEndpoint() {
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(2, 2)))
            .isTrue();
        assertThat(LineIntersection.intersectionPoint(
            new Point(0, 0), new Point(4, 0), new Point(2, 0), new Point(2, 2)))
            .contains(new Point2D.Double(2, 0));
        assertThat(LineIntersection.intersectionPoint(
            new Point(0, 0), new Point(-2, 0), new Point(0, 0), new Point(0, 2)))
            .contains(new Point2D.Double(0, 0));
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(0, 0), new Point(0, 0), new Point(0, 0)))
            .isTrue();
    }

    @Test
    void coversCollinearEndpointArrangementsOnHorizontalAndVerticalSegments() {
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(4, 0), new Point(6, 0), new Point(2, 0)))
            .isTrue();
        assertThat(LineIntersection.intersects(new Point(2, 0), new Point(6, 0), new Point(0, 0), new Point(8, 0)))
            .isTrue();
        assertThat(LineIntersection.intersects(new Point(0, 0), new Point(2, 0), new Point(4, 0), new Point(6, 0)))
            .isFalse();
        assertThat(LineIntersection.intersects(new Point(0, -4), new Point(0, -1), new Point(0, -3), new Point(0, -2)))
            .isTrue();
        assertThat(LineIntersection.intersects(new Point(0, -4), new Point(0, -1), new Point(0, 2), new Point(0, 4)))
            .isFalse();
    }

    @Test
    void returnsEitherSharedEndpointWhenCollinearSegmentsTouch() {
        assertThat(LineIntersection.intersectionPoint(
            new Point(0, 0), new Point(-2, 0), new Point(2, 0), new Point(0, 0)))
            .contains(new Point2D.Double(0, 0));
        assertThat(LineIntersection.intersectionPoint(
            new Point(-2, 0), new Point(0, 0), new Point(2, 0), new Point(0, 0)))
            .contains(new Point2D.Double(0, 0));
    }
}
