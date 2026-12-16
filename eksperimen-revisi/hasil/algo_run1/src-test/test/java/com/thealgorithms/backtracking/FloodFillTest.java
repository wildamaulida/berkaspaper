package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class FloodFillTest {
    @Test
    void fillsAllEightConnectedPixelsOfTheOriginalColor() {
        int[][] image = {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};

        FloodFill.floodFill(image, 0, 0, 7, 1);

        assertThat(Arrays.deepToString(image)).isEqualTo("[[7, 7, 0], [7, 7, 0], [0, 0, 7]]");
    }

    @Test
    void pixelAccessorsAndNoOpCasesPreserveTheImage() {
        int[][] image = {{1, 2}, {3, 4}};
        assertThat(FloodFill.getPixel(image, 1, 0)).isEqualTo(3);
        FloodFill.putPixel(image, 1, 0, 9);
        assertThat(image[1][0]).isEqualTo(9);

        FloodFill.floodFill(image, 0, 0, 1, 1);
        FloodFill.floodFill(image, -1, 0, 5, 1);
        FloodFill.floodFill(image, 0, 2, 5, 1);
        FloodFill.floodFill(image, 0, 0, 5, 2);
        assertThat(Arrays.deepToString(image)).isEqualTo("[[1, 2], [9, 4]]");
    }
}
