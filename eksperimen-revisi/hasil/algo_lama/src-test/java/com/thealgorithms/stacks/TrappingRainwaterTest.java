package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TrappingRainwaterTest {
    @Test
    void matchesBruteForceForCanonicalAndBoundaryElevations() {
        int[][] elevations = {{4, 2, 0, 3, 2, 5}, {}, {5}, {1, 2}, {3, 2, 1}, {1, 2, 3}, {3, 0, 3}};
        for (int[] height : elevations) {
            assertThat(TrappingRainwater.trap(height)).isEqualTo(bruteForce(height));
        }
        assertThat(TrappingRainwater.trap(new int[] {4, 2, 0, 3, 2, 5})).isEqualTo(9);
    }

    private static int bruteForce(int[] height) {
        int water = 0;
        for (int i = 0; i < height.length; i++) {
            int leftMax = 0;
            int rightMax = 0;
            for (int j = 0; j <= i; j++) {
                leftMax = Math.max(leftMax, height[j]);
            }
            for (int j = i; j < height.length; j++) {
                rightMax = Math.max(rightMax, height[j]);
            }
            water += Math.max(0, Math.min(leftMax, rightMax) - height[i]);
        }
        return water;
    }
}
