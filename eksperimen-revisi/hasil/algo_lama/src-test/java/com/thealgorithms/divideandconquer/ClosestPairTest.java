package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class ClosestPairTest {
    @Test
    void shouldPartitionAndSortPointsOnEachAxis() {
        ClosestPair closestPair = new ClosestPair(0);
        ClosestPair.Location[] points = points(closestPair, new double[][] {{3, 4}, {1, 2}, {2, 0}, {1, 8}});

        int pivot = closestPair.xPartition(points, 0, points.length - 1);

        assertThat(points[pivot].x).isEqualTo(1);
        assertThat(java.util.Arrays.stream(points).mapToDouble(point -> point.x).toArray()).isSorted();
        closestPair.yQuickSort(points, 0, points.length - 1);
        assertThat(java.util.Arrays.stream(points).mapToDouble(point -> point.y).toArray()).isSorted();
    }

    @Test
    void shouldHandleBruteForceBoundarySizes() {
        ClosestPair closestPair = new ClosestPair(0);
        assertThat(closestPair.bruteForce(new ClosestPair.Location[0])).isZero();
        assertThat(closestPair.bruteForce(points(closestPair, new double[][] {{4, 5}}))).isZero();

        ClosestPair.setMinNum(Double.MAX_VALUE);
        assertThat(closestPair.bruteForce(points(closestPair, new double[][] {{0, 0}, {3, 4}}))).isEqualTo(5.0);
        ClosestPair.setMinNum(Double.MAX_VALUE);
        assertThat(closestPair.bruteForce(points(closestPair, new double[][] {{0, 0}, {3, 4}, {1, 1}})))
            .isEqualTo(Math.sqrt(2));
    }

    @Test
    void shouldFindClosestPairUsingBruteForceOracle() {
        ClosestPair closestPair = new ClosestPair(7);
        closestPair.array = points(closestPair, new double[][] {{8, 8}, {1, 7}, {4, 4}, {2, 2}, {5, 3}, {9, 1}, {3, 3}});
        closestPair.xQuickSort(closestPair.array, 0, closestPair.array.length - 1);
        ClosestPair.setMinNum(Double.MAX_VALUE);
        ClosestPair.setSecondCount(0);

        double expected = bruteForceDistance(closestPair.array);

        assertThat(closestPair.closestPair(closestPair.array, closestPair.array.length)).isEqualTo(expected);
    }

    @Test
    void shouldPrintTheClosestPairFromMain() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        ClosestPair.setMinNum(Double.MAX_VALUE);
        ClosestPair.setSecondCount(0);
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            ClosestPair.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        assertThat(output.toString(StandardCharsets.UTF_8)).contains("Minimum Distance : " + Math.sqrt(2));
    }

    private static ClosestPair.Location[] points(ClosestPair owner, double[][] coordinates) {
        ClosestPair.Location[] result = new ClosestPair.Location[coordinates.length];
        for (int index = 0; index < coordinates.length; index++) {
            result[index] = owner.buildLocation(coordinates[index][0], coordinates[index][1]);
        }
        return result;
    }

    private static double bruteForceDistance(ClosestPair.Location[] points) {
        double best = Double.MAX_VALUE;
        for (int first = 0; first < points.length; first++) {
            for (int second = first + 1; second < points.length; second++) {
                best = Math.min(best, Math.hypot(points[first].x - points[second].x, points[first].y - points[second].y));
            }
        }
        return best;
    }
}
