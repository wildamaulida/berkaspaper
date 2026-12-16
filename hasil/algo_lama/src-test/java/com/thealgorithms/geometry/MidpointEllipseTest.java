package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.Test;

final class MidpointEllipseTest {
    @Test
    void shouldDrawPointAndDegenerateAxesExactly() {
        assertThat(MidpointEllipse.drawEllipse(2, -1, 0, 0))
            .hasSize(1)
            .first()
            .satisfies(point -> assertThat(point).containsExactly(2, -1));
        assertThat(MidpointEllipse.drawEllipse(2, -1, 0, 2))
            .extracting(point -> Arrays.toString(point))
            .containsExactly("[2, -3]", "[2, -2]", "[2, -1]", "[2, 0]", "[2, 1]");
        assertThat(MidpointEllipse.drawEllipse(2, -1, 2, 0))
            .extracting(point -> Arrays.toString(point))
            .containsExactly("[0, -1]", "[1, -1]", "[2, -1]", "[3, -1]", "[4, -1]");
    }

    @Test
    void shouldDrawSymmetricNondegenerateEllipseWithinItsAnalyticBounds() {
        var points = MidpointEllipse.drawEllipse(3, 4, 4, 2);
        Set<String> coordinates = StreamSupport.stream(points.spliterator(), false)
            .map(point -> Arrays.toString(point).replaceAll("[\\[\\] ]", ""))
            .collect(Collectors.toSet());

        assertThat(coordinates).contains("3,6", "3,2", "7,4", "-1,4");
        assertThat(points).allSatisfy(point -> {
            assertThat(point[0]).isBetween(-1, 7);
            assertThat(point[1]).isBetween(2, 6);
        });
    }
}
