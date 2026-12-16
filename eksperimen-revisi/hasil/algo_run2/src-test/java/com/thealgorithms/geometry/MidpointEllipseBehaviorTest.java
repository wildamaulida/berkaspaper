package com.thealgorithms.geometry;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class MidpointEllipseBehaviorTest {

    @Test
    void zeroAxesProduceTheExpectedPointOrAxisAlignedSegment() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(2, -1, 0, 0))).containsExactly("[2, -1]");
        assertThat(coordinates(MidpointEllipse.drawEllipse(2, -1, 0, 2)))
            .containsExactly("[2, -3]", "[2, -2]", "[2, -1]", "[2, 0]", "[2, 1]");
        assertThat(coordinates(MidpointEllipse.drawEllipse(2, -1, 2, 0)))
            .containsExactly("[0, -1]", "[1, -1]", "[2, -1]", "[3, -1]", "[4, -1]");
    }

    @Test
    void unitEllipseEmitsItsFourCardinalPixelsInBothMidpointRegions() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 1, 1)))
            .containsExactly("[0, 1]", "[0, 1]", "[0, -1]", "[0, -1]",
                "[1, 0]", "[-1, 0]", "[1, 0]", "[-1, 0]");
    }

    @Test
    void widerEllipseUsesBothRegionsAndAppliesCenterTranslation() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(2, 3, 2, 1)))
            .containsExactly("[2, 4]", "[2, 4]", "[2, 2]", "[2, 2]",
                "[3, 4]", "[1, 4]", "[3, 2]", "[1, 2]",
                "[4, 3]", "[0, 3]", "[4, 3]", "[0, 3]");
    }

    @Test
    void tallEllipseUsesTheAlternateSecondRegionDecision() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 2, 4)))
            .containsExactly("[0, 4]", "[0, 4]", "[0, -4]", "[0, -4]",
                "[1, 3]", "[-1, 3]", "[1, -3]", "[-1, -3]",
                "[2, 2]", "[-2, 2]", "[2, -2]", "[-2, -2]",
                "[2, 1]", "[-2, 1]", "[2, -1]", "[-2, -1]",
                "[2, 0]", "[-2, 0]", "[2, 0]", "[-2, 0]");
    }

    @Test
    void nontrivialEllipseEmitsTheExpectedLatticeBoundary() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 3, 2)))
            .containsExactly("[0, 2]", "[0, 2]", "[0, -2]", "[0, -2]",
                "[1, 2]", "[-1, 2]", "[1, -2]", "[-1, -2]",
                "[2, 1]", "[-2, 1]", "[2, -1]", "[-2, -1]",
                "[3, 0]", "[-3, 0]", "[3, 0]", "[-3, 0]");
    }

    @Test
    void elongatedEllipseEmitsExpectedPointsAcrossBothDecisionRegions() {
        assertThat(coordinates(MidpointEllipse.drawEllipse(0, 0, 5, 3)))
            .containsExactly("[0, 3]", "[0, 3]", "[0, -3]", "[0, -3]",
                "[1, 3]", "[-1, 3]", "[1, -3]", "[-1, -3]",
                "[2, 3]", "[-2, 3]", "[2, -3]", "[-2, -3]",
                "[3, 2]", "[-3, 2]", "[3, -2]", "[-3, -2]",
                "[4, 2]", "[-4, 2]", "[4, -2]", "[-4, -2]",
                "[5, 1]", "[-5, 1]", "[5, -1]", "[-5, -1]",
                "[5, 0]", "[-5, 0]", "[5, 0]", "[-5, 0]");
    }

    private static List<String> coordinates(List<int[]> points) {
        return points.stream().map(Arrays::toString).toList();
    }
}
