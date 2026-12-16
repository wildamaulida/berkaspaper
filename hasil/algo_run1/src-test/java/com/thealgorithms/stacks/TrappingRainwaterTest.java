package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TrappingRainwaterTest {
    @Test
    void computesTrappedWaterForBasinsAndFlatProfiles() {
        assertThat(TrappingRainwater.trap(new int[] {4, 2, 0, 3, 2, 5})).isEqualTo(9);
        assertThat(TrappingRainwater.trap(new int[] {3, 0, 2, 0, 4})).isEqualTo(7);
        assertThat(TrappingRainwater.trap(new int[] {2, 2, 2})).isZero();
    }

    @Test
    void returnsZeroWhenThereIsNoInteriorOrNoBars() {
        assertThat(TrappingRainwater.trap(new int[0])).isZero();
        assertThat(TrappingRainwater.trap(new int[] {3})).isZero();
        assertThat(TrappingRainwater.trap(new int[] {1, 2, 3})).isZero();
    }
}
