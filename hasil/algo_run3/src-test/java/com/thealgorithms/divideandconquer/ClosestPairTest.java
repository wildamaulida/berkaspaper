package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ClosestPairTest {
    private ClosestPair closestPair;

    @BeforeEach
    void setUp() {
        ClosestPair.setMinNum(Double.MAX_VALUE);
        ClosestPair.setSecondCount(0);
        closestPair = new ClosestPair(5);
    }

    @AfterEach
    void resetStaticState() {
        ClosestPair.setMinNum(Double.MAX_VALUE);
        ClosestPair.setSecondCount(0);
    }

    @Test
    void partitionsAndSortsPointsByEachCoordinate() {
        ClosestPair.Location[] points = locations(new double[][] {{3, 8}, {1, 4}, {2, 6}});

        assertThat(closestPair.xPartition(points, 0, 2)).isEqualTo(1);
        assertThat(points[0].x).isEqualTo(1);
        assertThat(points[1].x).isEqualTo(2);
        closestPair.xQuickSort(points, 0, points.length - 1);
        assertThat(points).extracting(point -> point.x).containsExactly(1.0, 2.0, 3.0);

        ClosestPair.Location[] byY = locations(new double[][] {{3, 8}, {1, 4}, {2, 6}});
        assertThat(closestPair.yPartition(byY, 0, 2)).isEqualTo(1);
        closestPair.yQuickSort(byY, 0, byY.length - 1);
        assertThat(byY).extracting(point -> point.y).containsExactly(4.0, 6.0, 8.0);
    }

    @Test
    void findsTheClosestPairByBruteForceAndAcrossRecursiveHalves() {
        ClosestPair.Location[] threePoints = locations(new double[][] {{0, 0}, {3, 0}, {1, 1}});
        assertThat(closestPair.bruteForce(threePoints)).isEqualTo(Math.sqrt(2));
        assertThat(closestPair.bruteForce(new ClosestPair.Location[] {threePoints[0], threePoints[1]})).isEqualTo(3);
        assertThat(closestPair.bruteForce(new ClosestPair.Location[] {threePoints[0]})).isZero();

        ClosestPair.Location[] fourPoints = locations(new double[][] {{0, 0}, {1, 10}, {2, 1}, {3, 11}});
        closestPair.xQuickSort(fourPoints, 0, fourPoints.length - 1);
        ClosestPair.setMinNum(Double.MAX_VALUE);
        assertThat(closestPair.closestPair(fourPoints, fourPoints.length)).isEqualTo(Math.sqrt(5));

        ClosestPair.Location[] separatedPairs = locations(new double[][] {{0, 0}, {1, 0}, {10, 0}, {11, 0}});
        closestPair.xQuickSort(separatedPairs, 0, separatedPairs.length - 1);
        assertThat(closestPair.closestPair(separatedPairs, separatedPairs.length)).isEqualTo(1);
    }

    @Test
    void buildsLocationsAndHandlesSmallClosestPairInputs() {
        ClosestPair.Location first = closestPair.buildLocation(-2, 5);
        ClosestPair.Location second = closestPair.buildLocation(1, 1);

        assertThat(closestPair.closestPair(new ClosestPair.Location[] {first, second}, 2)).isEqualTo(5);
        assertThat(closestPair.point1).isSameAs(first);
        assertThat(closestPair.point2).isSameAs(second);
        assertThat(closestPair.closestPair(new ClosestPair.Location[] {first}, 1)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void rejectsAnEmptyPointSet() {
        assertThatThrownBy(() -> closestPair.closestPair(new ClosestPair.Location[0], 0)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void runsTheDemonstrationEntryPoint() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        try (PrintStream capturedOutput = new PrintStream(output)) {
            System.setOut(capturedOutput);
            ClosestPair.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        assertThat(output.toString()).contains("Minimum Distance :");
    }

    private ClosestPair.Location[] locations(double[][] coordinates) {
        ClosestPair.Location[] result = new ClosestPair.Location[coordinates.length];
        for (int i = 0; i < coordinates.length; i++) {
            result[i] = closestPair.buildLocation(coordinates[i][0], coordinates[i][1]);
        }
        return result;
    }
}
