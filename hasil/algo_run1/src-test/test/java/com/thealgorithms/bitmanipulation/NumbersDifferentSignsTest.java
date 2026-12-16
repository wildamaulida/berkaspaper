package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class NumbersDifferentSignsTest {
    @Test
    void comparesSignsForPositiveAndNegativeInputs() {
        assertThat(NumbersDifferentSigns.differentSigns(4, -2)).isTrue();
        assertThat(NumbersDifferentSigns.differentSigns(-4, 2)).isTrue();
        assertThat(NumbersDifferentSigns.differentSigns(4, 2)).isFalse();
        assertThat(NumbersDifferentSigns.differentSigns(-4, -2)).isFalse();
    }

    @Test
    @Tag("suspected-bug")
    void zeroDoesNotHaveAnOppositeSignToNegativeValues() {
        assertThat(NumbersDifferentSigns.differentSigns(0, -1))
            .as("zero has no positive or negative sign")
            .isFalse();
    }
}
