package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FloodFillTest {
    @Test
    void fillsAllConnectedPixelsAndPreservesOtherColors() {
        int[][] image = {{1, 1, 0}, {0, 1, 0}, {0, 0, 1}};

        FloodFill.floodFill(image, 0, 0, 2, 1);

        assertThat(image).isDeepEqualTo(new int[][] {{2, 2, 0}, {0, 2, 0}, {0, 0, 2}});
    }

    @Test
    void pixelAccessAndNoOpCasesPreserveImage() {
        int[][] image = {{4, 5}, {6, 7}};
        assertThat(FloodFill.getPixel(image, 1, 0)).isEqualTo(6);
        FloodFill.putPixel(image, 0, 1, 8);
        assertThat(image).isDeepEqualTo(new int[][] {{4, 8}, {6, 7}});

        FloodFill.floodFill(image, 0, 0, 4, 4);
        FloodFill.floodFill(image, -1, 0, 9, 4);
        FloodFill.floodFill(image, 0, 2, 9, 4);
        assertThat(image).isDeepEqualTo(new int[][] {{4, 8}, {6, 7}});
    }
}
