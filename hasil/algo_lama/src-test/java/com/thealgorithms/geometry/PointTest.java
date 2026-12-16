package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Comparator;
import org.junit.jupiter.api.Test;

final class PointTest {
    @Test
    void shouldComparePointsByYThenXAndFormatThem() {
        assertThat(new Point(1, 2).compareTo(new Point(9, 2))).isLessThan(0);
        assertThat(new Point(2, 1).compareTo(new Point(-3, 2))).isLessThan(0);
        assertThat(new Point(1, 2).compareTo(new Point(1, 2))).isZero();
        assertThat(new Point(-3, 5).toString()).isEqualTo("(-3, 5)");
    }

    @Test
    void shouldCalculateClockwiseCounterclockwiseAndCollinearOrientations() {
        Point origin = new Point(0, 0);
        assertThat(Point.orientation(origin, new Point(2, 0), new Point(1, 1))).isPositive();
        assertThat(Point.orientation(origin, new Point(2, 0), new Point(1, -1))).isNegative();
        assertThat(Point.orientation(origin, new Point(2, 0), new Point(1, 0))).isZero();
    }

    @Test
    void shouldOrderPointsAroundThePivotByPolarAngle() {
        Point pivot = new Point(0, 0);
        Comparator<Point> order = pivot.polarOrder();
        assertThat(order.compare(new Point(2, 0), new Point(0, 2))).isNegative();
        assertThat(order.compare(new Point(0, 2), new Point(-2, 0))).isNegative();
        assertThat(order.compare(new Point(-2, 0), new Point(0, -2))).isNegative();
        assertThat(order.compare(new Point(1, 0), new Point(3, 0))).isPositive();
        assertThatThrownBy(() -> pivot.compareTo(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> order.compare(null, new Point(1, 1))).isInstanceOf(NullPointerException.class);
    }
}
