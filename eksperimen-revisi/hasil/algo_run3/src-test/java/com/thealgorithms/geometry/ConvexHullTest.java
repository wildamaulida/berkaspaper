package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ConvexHullTest {
    @Test
    void bruteForceHullIncludesOnlyExtremeVerticesInNaturalOrder() {
        List<Point> points = List.of(new Point(0, 0), new Point(2, 0), new Point(4, 0), new Point(4, 3), new Point(0, 3), new Point(2, 1));
        assertThat(ConvexHull.convexHullBruteForce(points))
            .containsExactly(new Point(0, 0), new Point(4, 0), new Point(0, 3), new Point(4, 3));
    }

    @Test
    void recursiveHullReturnsCounterClockwiseBoundaryAndHandlesSmallInputs() {
        List<Point> points = new ArrayList<>(List.of(new Point(2, 1), new Point(0, 3), new Point(4, 3), new Point(4, 0), new Point(0, 0), new Point(2, 0)));
        assertThat(ConvexHull.convexHullRecursive(points))
            .containsExactly(new Point(0, 0), new Point(4, 0), new Point(4, 3), new Point(0, 3));
        assertThat(ConvexHull.convexHullRecursive(List.of())).isEmpty();
        assertThat(ConvexHull.convexHullRecursive(List.of(new Point(2, 1), new Point(1, 0))))
            .containsExactly(new Point(1, 0), new Point(2, 1));
    }

    @Test
    void recursiveHullCollapsesCollinearPointsToEndpoints() {
        assertThat(ConvexHull.convexHullRecursive(new ArrayList<>(List.of(new Point(2, 2), new Point(0, 0), new Point(1, 1), new Point(3, 3)))))
            .containsExactly(new Point(0, 0), new Point(3, 3));
        assertThat(ConvexHull.convexHullBruteForce(List.of())).isEmpty();
    }
}
