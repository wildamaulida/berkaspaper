package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NumbersDifferentSignsTest {
    @Test
    void checksSignsAcrossZeroAndIntegerBounds() {
        assertThat(NumbersDifferentSigns.differentSigns(-1, 1)).isTrue();
        assertThat(NumbersDifferentSigns.differentSigns(Integer.MIN_VALUE, Integer.MAX_VALUE)).isTrue();
        assertThat(NumbersDifferentSigns.differentSigns(0, -1)).isTrue();
        assertThat(NumbersDifferentSigns.differentSigns(0, 1)).isFalse();
        assertThat(NumbersDifferentSigns.differentSigns(-8, -2)).isFalse();
        assertThat(NumbersDifferentSigns.differentSigns(2, 8)).isFalse();
    }
}
