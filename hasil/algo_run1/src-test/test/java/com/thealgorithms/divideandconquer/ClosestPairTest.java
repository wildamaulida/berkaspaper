package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClosestPairTest {

    private ClosestPair closestPair;

    @BeforeEach
    void resetSharedState() {
        ClosestPair.setMinNum(Double.MAX_VALUE);
        ClosestPair.setSecondCount(0);
        closestPair = new ClosestPair(0);
    }

    @Test
    void shouldBuildLocationsAndPartitionPointsByEitherCoordinate() {
        ClosestPair.Location[] xPoints = {
            closestPair.buildLocation(3, 0),
            closestPair.buildLocation(1, 0),
            closestPair.buildLocation(2, 0)
        };
        ClosestPair.Location[] yPoints = {
            closestPair.buildLocation(0, 3),
            closestPair.buildLocation(0, 1),
            closestPair.buildLocation(0, 2)
        };

        assertThat(closestPair.xPartition(xPoints, 0, 2)).isEqualTo(1);
        assertThat(xPoints).extracting(point -> point.x).containsExactly(1.0, 2.0, 3.0);
        assertThat(closestPair.yPartition(yPoints, 0, 2)).isEqualTo(1);
        assertThat(yPoints).extracting(point -> point.y).containsExactly(1.0, 2.0, 3.0);
        assertThat(closestPair.buildLocation(7, 8).x).isEqualTo(7.0);
    }

    @Test
    void shouldSortPointsByXAndY() {
        ClosestPair.Location[] points = {
            closestPair.buildLocation(3, 7),
            closestPair.buildLocation(1, 9),
            closestPair.buildLocation(2, 1)
        };

        closestPair.xQuickSort(points, 0, points.length - 1);
        assertThat(points).extracting(point -> point.x).containsExactly(1.0, 2.0, 3.0);
        closestPair.yQuickSort(points, 0, points.length - 1);
        assertThat(points).extracting(point -> point.y).containsExactly(1.0, 7.0, 9.0);
        closestPair.xQuickSort(points, 0, 0);
        closestPair.yQuickSort(points, 0, -1);
    }

    @Test
    void shouldMeasureBruteForcePairsAndReturnZeroForFewerThanTwoPoints() {
        assertThat(closestPair.bruteForce(new ClosestPair.Location[0])).isZero();
        assertThat(closestPair.bruteForce(new ClosestPair.Location[] {closestPair.buildLocation(0, 0)})).isZero();
        assertThat(closestPair.bruteForce(new ClosestPair.Location[] {
            closestPair.buildLocation(0, 0),
            closestPair.buildLocation(3, 4)
        })).isEqualTo(5.0);

        ClosestPair.Location[] points = {
            closestPair.buildLocation(0, 0),
            closestPair.buildLocation(3, 4),
            closestPair.buildLocation(1, 0)
        };
        assertThat(closestPair.bruteForce(points)).isEqualTo(1.0);
        assertThat(closestPair.point1).isSameAs(points[0]);
        assertThat(closestPair.point2).isSameAs(points[2]);
    }

    @Test
    void shouldFindClosestPairAcrossRecursiveHalves() {
        ClosestPair.Location[] points = {
            closestPair.buildLocation(0, 0),
            closestPair.buildLocation(4, 10),
            closestPair.buildLocation(5, 11),
            closestPair.buildLocation(10, 0)
        };
        closestPair.xQuickSort(points, 0, points.length - 1);

        assertThat(closestPair.closestPair(points, points.length)).isCloseTo(Math.sqrt(2.0), within(1.0e-10));
        assertThat(closestPair.point1).isNotNull();
        assertThat(closestPair.point2).isNotNull();
    }

    @Test
    void shouldRunDemonstrationEntryPoint() {
        ClosestPair.main(new String[0]);
    }
}
