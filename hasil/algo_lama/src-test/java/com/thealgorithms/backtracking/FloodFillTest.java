package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class FloodFillTest {
    @Test
    @Timeout(2)
    void fillsEightConnectedRegionAndPreservesOtherColors() {
        int[][] image = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

        FloodFill.floodFill(image, 0, 0, 7, 1);

        assertThat(image[0]).containsExactly(7, 0, 0);
        assertThat(image[1]).containsExactly(0, 7, 0);
        assertThat(image[2]).containsExactly(0, 0, 7);
    }

    @Test
    @Timeout(2)
    void handlesNoOpAndOutOfBoundsSeedsAndPixelAccess() {
        int[][] image = {{2, 2}, {3, 2}};
        FloodFill.floodFill(image, 0, 0, 2, 2);
        FloodFill.floodFill(image, -1, 0, 9, 2);
        assertThat(image[0]).containsExactly(2, 2);
        assertThat(image[1]).containsExactly(3, 2);
        assertThat(FloodFill.getPixel(image, 1, 0)).isEqualTo(3);
        FloodFill.putPixel(image, 1, 0, 8);
        assertThat(image[1][0]).isEqualTo(8);
    }
}
