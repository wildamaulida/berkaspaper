package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EgyptianFractionTest {
    @Test
    void decomposesProperFractionsIntoUnitFractions() {
        assertThat(EgyptianFraction.getEgyptianFraction(2, 3)).containsExactly("1/2", "1/6");
        assertThat(EgyptianFraction.getEgyptianFraction(3, 10)).containsExactly("1/4", "1/20");
    }

    @Test
    void handlesZeroAndAnIntegerFraction() {
        assertThat(EgyptianFraction.getEgyptianFraction(0, 5)).isEmpty();
        assertThat(EgyptianFraction.getEgyptianFraction(1, 4)).containsExactly("1/4");
    }
}
