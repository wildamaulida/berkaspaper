package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DigitSeparationTest {
    private final DigitSeparation digitSeparation = new DigitSeparation();

    @Test
    void separatesDigitsInBothOrders() {
        assertThat(digitSeparation.digitSeparationReverseOrder(12345)).containsExactly(5L, 4L, 3L, 2L, 1L);
        assertThat(digitSeparation.digitSeparationForwardOrder(12345)).containsExactly(1L, 2L, 3L, 4L, 5L);
    }

    @Test
    void handlesZeroSingleDigitsAndNegativeNumbers() {
        assertThat(digitSeparation.digitSeparationReverseOrder(0)).containsExactly(0L);
        assertThat(digitSeparation.digitSeparationForwardOrder(7)).containsExactly(7L);
        assertThat(digitSeparation.digitSeparationForwardOrder(-420)).containsExactly(4L, 2L, 0L);
    }
}
