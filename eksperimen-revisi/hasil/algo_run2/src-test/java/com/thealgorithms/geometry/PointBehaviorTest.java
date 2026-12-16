package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PointBehaviorTest {

    @Test
    void comparesByYThenXAndFormatsCoordinates() {
        assertThat(new Point(1, 2).compareTo(new Point(9, 2))).isNegative();
        assertThat(new Point(1, 2).compareTo(new Point(0, 3))).isNegative();
        assertThat(new Point(1, 2).compareTo(new Point(1, 2))).isZero();
        assertThat(new Point(-3, 5).toString()).isEqualTo("(-3, 5)");
    }

    @Test
    void orientationDistinguishesCounterclockwiseClockwiseAndCollinearPoints() {
        Point origin = new Point(0, 0);

        assertThat(Point.orientation(origin, new Point(2, 0), new Point(1, 2))).isEqualTo(1);
        assertThat(Point.orientation(origin, new Point(2, 0), new Point(1, -2))).isEqualTo(-1);
        assertThat(Point.orientation(origin, new Point(2, 0), new Point(5, 0))).isZero();
    }

    @Test
    void polarOrderSeparatesUpperAndLowerHalfPlanesAndOrdersHorizontalPoints() {
        Point pivot = new Point(0, 0);
        var polarOrder = pivot.polarOrder();

        assertThat(polarOrder.compare(new Point(1, 1), new Point(0, -1))).isNegative();
        assertThat(polarOrder.compare(new Point(0, -1), new Point(1, 1))).isPositive();
        assertThat(polarOrder.compare(new Point(1, 0), new Point(3, 0))).isPositive();
        assertThat(polarOrder.compare(new Point(1, 0), new Point(0, 2))).isNegative();
        assertThat(polarOrder.compare(new Point(0, 2), new Point(1, 0))).isPositive();
        assertThat(polarOrder.compare(new Point(0, -2), new Point(2, -1))).isNegative();
    }
}
