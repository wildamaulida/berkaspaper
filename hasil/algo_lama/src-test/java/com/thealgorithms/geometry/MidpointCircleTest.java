package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

final class MidpointCircleTest {
    @Test
    void shouldReturnCenterForZeroRadiusAndSymmetricPointsForPositiveRadius() {
        assertThat(MidpointCircle.generateCirclePoints(3, -2, 0))
            .hasSize(1)
            .first()
            .satisfies(point -> assertThat(point).containsExactly(3, -2));

        Set<String> coordinates = coordinateSet(MidpointCircle.generateCirclePoints(3, -2, 2));
        assertThat(coordinates).containsExactlyInAnyOrder(
            "5,-2", "1,-2", "5,-1", "1,-1", "5,-3", "1,-3",
            "4,0", "2,0", "4,-4", "2,-4", "3,0", "3,-4"
        );
        assertThat(MidpointCircle.generateCirclePoints(0, 0, 1)).hasSize(16);
    }

    private static Set<String> coordinateSet(Iterable<int[]> points) {
        return java.util.stream.StreamSupport.stream(points.spliterator(), false)
            .map(point -> Arrays.toString(point).replaceAll("[\\[\\] ]", ""))
            .collect(Collectors.toSet());
    }
}
