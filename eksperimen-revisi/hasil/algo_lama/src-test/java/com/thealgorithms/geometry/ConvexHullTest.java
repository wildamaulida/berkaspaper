package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class ConvexHullTest {
    @Test
    void shouldReturnExtremeVerticesAndCounterClockwiseOrder() {
        List<Point> points = List.of(
            new Point(0, 0), new Point(4, 0), new Point(4, 4), new Point(0, 4),
            new Point(2, 2), new Point(1, 0), new Point(0, 0)
        );
        List<Point> expected = List.of(new Point(0, 0), new Point(4, 0), new Point(4, 4), new Point(0, 4));

        assertThat(ConvexHull.convexHullRecursive(new ArrayList<>(points))).containsExactlyElementsOf(expected);
    }

    @Test
    @Tag("suspected-bug")
    void shouldReturnAllExtremeVerticesWithTheBruteForceMethod() {
        assertThat(ConvexHull.convexHullBruteForce(List.of(
            new Point(0, 0), new Point(4, 0), new Point(4, 4), new Point(0, 4),
            new Point(2, 2), new Point(1, 0), new Point(0, 0)
        ))).containsExactly(new Point(0, 0), new Point(4, 0), new Point(4, 4), new Point(0, 4));
    }

    @Test
    void shouldHandleSmallCollinearAndEmptyInputs() {
        assertThat(ConvexHull.convexHullBruteForce(List.of())).isEmpty();
        assertThat(ConvexHull.convexHullBruteForce(List.of(new Point(0, 0), new Point(4, 0), new Point(0, 4))))
            .containsExactly(new Point(0, 0), new Point(4, 0), new Point(0, 4));
        assertThat(ConvexHull.convexHullRecursive(List.of())).isEmpty();
        assertThat(ConvexHull.convexHullRecursive(List.of(new Point(2, 2)))).containsExactly(new Point(2, 2));
        List<Point> collinearPair = new ArrayList<>(List.of(new Point(3, 0), new Point(1, 0)));
        assertThat(ConvexHull.convexHullRecursive(collinearPair)).containsExactly(new Point(1, 0), new Point(3, 0));
        List<Point> collinear = new ArrayList<>(List.of(
            new Point(0, 0), new Point(2, 0), new Point(4, 0), new Point(1, 0), new Point(0, 0)
        ));
        assertThat(ConvexHull.convexHullRecursive(collinear)).containsExactly(new Point(0, 0), new Point(4, 0));
    }

    @Test
    void shouldRejectNullPointCollections() {
        assertThatThrownBy(() -> ConvexHull.convexHullBruteForce(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> ConvexHull.convexHullRecursive(null)).isInstanceOf(NullPointerException.class);
    }
}
