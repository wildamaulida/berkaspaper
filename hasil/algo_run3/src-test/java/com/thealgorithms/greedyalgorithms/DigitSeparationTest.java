package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class DigitSeparationTest {

    private final DigitSeparation digitSeparation = new DigitSeparation();

    @Test
    void separatesDigitsInBothOrders() {
        assertThat(digitSeparation.digitSeparationReverseOrder(12045)).containsExactly(5L, 4L, 0L, 2L, 1L);
        assertThat(digitSeparation.digitSeparationForwardOrder(12045)).containsExactly(1L, 2L, 0L, 4L, 5L);
    }

    @Test
    void representsZeroAndNegativeValues() {
        assertThat(digitSeparation.digitSeparationReverseOrder(0)).containsExactly(0L);
        assertThat(digitSeparation.digitSeparationForwardOrder(-307)).containsExactly(3L, 0L, 7L);
        assertThat(digitSeparation.digitSeparationForwardOrder(Long.MIN_VALUE))
            .isEqualTo(List.of(9L, 2L, 2L, 3L, 3L, 7L, 2L, 0L, 3L, 6L, 8L, 5L, 4L, 7L, 7L, 5L, 8L, 0L, 8L));
    }
}
