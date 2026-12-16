package com.thealgorithms.divideandconquer;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClosestPairBehaviorTest {
    private ClosestPair subject;

    @BeforeEach
    void resetGlobalState() {
        ClosestPair.setMinNum(Double.MAX_VALUE);
        ClosestPair.setSecondCount(0);
        subject = new ClosestPair(0);
    }

    @AfterEach
    void clearGlobalState() {
        ClosestPair.setMinNum(Double.MAX_VALUE);
        ClosestPair.setSecondCount(0);
    }

    @Test
    void bruteForceHandlesEmptySingletonAndSmallPointSets() {
        assertThat(subject.bruteForce(new ClosestPair.Location[0])).isZero();
        assertThat(subject.bruteForce(new ClosestPair.Location[] {point(4, -2)})).isZero();
        assertThat(subject.bruteForce(new ClosestPair.Location[] {point(0, 0), point(3, 4)})).isEqualTo(5.0);
        assertThat(subject.bruteForce(new ClosestPair.Location[] {point(0, 0), point(1, 0), point(4, 0)}))
            .isEqualTo(1.0);
    }

    @Test
    void closestPairChecksBaseCaseAndCrossesTheDivideBoundary() {
        ClosestPair.Location[] threePoints = {point(0, 0), point(1, 0), point(5, 0)};
        assertThat(subject.closestPair(threePoints, threePoints.length)).isEqualTo(1.0);

        ClosestPair.Location[] fourPoints = {point(0, 0), point(2, 10), point(3, 0), point(5, 10)};
        subject.xQuickSort(fourPoints, 0, fourPoints.length - 1);
        assertThat(subject.closestPair(fourPoints, fourPoints.length)).isEqualTo(3.0);
    }

    @Test
    void sortsLocationsOnEitherCoordinateAndPartitionsAtThePivot() {
        ClosestPair.Location[] byX = {point(3, 0), point(1, 0), point(2, 0)};
        assertThat(subject.xPartition(byX, 0, 2)).isEqualTo(1);
        assertThat(byX).extracting(location -> location.x).containsExactly(1.0, 2.0, 3.0);

        ClosestPair.Location[] byY = {point(0, 3), point(0, 1), point(0, 2)};
        assertThat(subject.yPartition(byY, 0, 2)).isEqualTo(1);
        assertThat(byY).extracting(location -> location.y).containsExactly(1.0, 2.0, 3.0);

        ClosestPair.Location[] unsortedX = {point(3, 0), point(1, 0), point(2, 0)};
        subject.xQuickSort(unsortedX, 0, unsortedX.length - 1);
        assertThat(unsortedX).extracting(location -> location.x).containsExactly(1.0, 2.0, 3.0);

        ClosestPair.Location[] unsortedY = {point(0, 3), point(0, 1), point(0, 2)};
        subject.yQuickSort(unsortedY, 0, unsortedY.length - 1);
        assertThat(unsortedY).extracting(location -> location.y).containsExactly(1.0, 2.0, 3.0);
        subject.xQuickSort(unsortedX, 1, 1);
        subject.yQuickSort(unsortedY, 1, 1);
    }

    @Test
    void mainPrintsTheKnownClosestDistance() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            ClosestPair.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }
        assertThat(output.toString(StandardCharsets.UTF_8)).contains("Minimum Distance : 1.4142135623730951");
    }

    private ClosestPair.Location point(double x, double y) {
        return subject.buildLocation(x, y);
    }
}
