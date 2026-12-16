package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class FloodFillTests {
    @Test
    void fillsAllEightConnectedPixelsAndLeavesOtherColorsAlone() {
        int[][] image = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

        FloodFill.floodFill(image, 0, 0, 2, 1);

        assertArrayEquals(new int[][] {{2, 0, 0}, {0, 2, 0}, {0, 0, 2}}, image);
    }

    @Test
    void pixelAccessAndNoOpCallsPreserveImageState() {
        int[][] image = {{4, 5}, {6, 7}};
        assertThat(FloodFill.getPixel(image, 1, 0)).isEqualTo(6);
        FloodFill.putPixel(image, 1, 0, 8);
        FloodFill.floodFill(image, 0, 0, 4, 4);
        FloodFill.floodFill(image, -1, 0, 9, 4);
        FloodFill.floodFill(image, 0, 2, 9, 4);
        assertArrayEquals(new int[][] {{4, 5}, {8, 7}}, image);
    }
}
