package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PointTest {
    @Test
    void comparesByYThenXAndFormatsCoordinates() {
        List<Point> points = new ArrayList<>(List.of(new Point(1, 2), new Point(-1, 1), new Point(0, 1)));
        points.sort(Comparator.naturalOrder());
        assertThat(points).containsExactly(new Point(-1, 1), new Point(0, 1), new Point(1, 2));
        assertThat(new Point(-3, 7).toString()).isEqualTo("(-3, 7)");
    }

    @Test
    void computesOrientationAndPolarOrdering() {
        Point origin = new Point(0, 0);
        assertThat(Point.orientation(origin, new Point(3, 0), new Point(0, 2))).isPositive();
        assertThat(Point.orientation(origin, new Point(0, 2), new Point(3, 0))).isNegative();
        assertThat(Point.orientation(origin, new Point(1, 1), new Point(2, 2))).isZero();
        List<Point> points = new ArrayList<>(List.of(new Point(1, 1), new Point(-1, 0), new Point(0, 2), new Point(2, 0)));
        points.sort(origin.polarOrder());
        assertThat(points).containsExactly(new Point(2, 0), new Point(1, 1), new Point(0, 2), new Point(-1, 0));
    }

    @Test
    void sortsPolarPointsAcrossTheLowerHalfAndAlongTheHorizontalRay() {
        Point origin = new Point(0, 0);
        List<Point> points = new ArrayList<>(List.of(new Point(1, -1), new Point(-2, 0), new Point(1, 0), new Point(0, -2), new Point(-1, -1)));
        points.sort(origin.polarOrder());
        assertThat(points).containsExactly(new Point(1, 0), new Point(-2, 0), new Point(-1, -1), new Point(0, -2), new Point(1, -1));
    }

    @Test
    @Tag("suspected-bug")
    void computesOrientationWithoutOverflowAcrossTheIntegerDomain() {
        Point a = new Point(Integer.MIN_VALUE, 0);
        Point b = new Point(Integer.MAX_VALUE, 0);
        Point c = new Point(Integer.MIN_VALUE, 1);
        assertThat(Point.orientation(a, b, c)).isEqualTo(1);
    }
}
