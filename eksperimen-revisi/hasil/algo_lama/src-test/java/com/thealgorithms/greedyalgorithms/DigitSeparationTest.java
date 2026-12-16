package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class DigitSeparationTest {
    private final DigitSeparation separation = new DigitSeparation();

    @Test
    void separatesDigitsInBothOrdersIncludingZeroAndNegativeValues() {
        assertThat(separation.digitSeparationReverseOrder(12040)).containsExactly(0L, 4L, 0L, 2L, 1L);
        assertThat(separation.digitSeparationForwardOrder(-507)).containsExactly(5L, 0L, 7L);
        assertThat(separation.digitSeparationReverseOrder(0)).containsExactly(0L);
        assertThat(separation.digitSeparationForwardOrder(Long.MIN_VALUE))
            .containsExactly(9L, 2L, 2L, 3L, 3L, 7L, 2L, 0L, 3L, 6L, 8L, 5L, 4L, 7L, 7L, 5L, 8L, 0L, 8L);
    }

    @Test
    void outputsAreIndependentLists() {
        List<Long> forward = separation.digitSeparationForwardOrder(321);
        forward.set(0, 9L);
        assertThat(separation.digitSeparationForwardOrder(321)).containsExactly(3L, 2L, 1L);
        assertThat(separation.digitSeparationReverseOrder(321)).containsExactly(1L, 2L, 3L);
    }
}
