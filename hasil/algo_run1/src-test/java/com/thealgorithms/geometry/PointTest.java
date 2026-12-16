package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class PointTest {
    @Test
    void comparesByYThenXAndFormatsCoordinates() {
        List<Point> points = new ArrayList<>(List.of(new Point(2, 1), new Point(-1, 1), new Point(0, -2)));

        points.sort(Point::compareTo);

        assertThat(points).containsExactly(new Point(0, -2), new Point(-1, 1), new Point(2, 1));
        assertThat(new Point(-3, 4).toString()).isEqualTo("(-3, 4)");
    }

    @Test
    void orientationDistinguishesCounterclockwiseClockwiseAndCollinearTriples() {
        assertThat(Point.orientation(new Point(-1, -1), new Point(2, -1), new Point(-1, 2))).isPositive();
        assertThat(Point.orientation(new Point(-1, -1), new Point(-1, 2), new Point(2, -1))).isNegative();
        assertThat(Point.orientation(new Point(-2, -2), new Point(0, 0), new Point(3, 3))).isZero();
    }

    @Test
    void polarOrderStartsCounterclockwiseAndSortsSameRayByDistance() {
        Point origin = new Point(0, 0);
        List<Point> points = new ArrayList<>(List.of(
            new Point(0, -1), new Point(2, 0), new Point(1, 0), new Point(0, 1), new Point(-1, 0)));

        points.sort(origin.polarOrder());

        assertThat(points).containsExactly(
            new Point(2, 0), new Point(1, 0), new Point(0, 1), new Point(-1, 0), new Point(0, -1));
        assertThat(origin.polarOrder().compare(new Point(0, 2), new Point(0, -2))).isNegative();
        assertThat(origin.polarOrder().compare(new Point(0, -2), new Point(0, 2))).isPositive();
        assertThat(origin.polarOrder().compare(new Point(-1, -1), new Point(-2, -2))).isZero();
    }
}
