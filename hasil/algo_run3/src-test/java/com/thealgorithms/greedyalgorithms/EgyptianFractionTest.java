package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EgyptianFractionTest {

    @Test
    void decomposesProperFractionsIntoUnitFractions() {
        assertThat(EgyptianFraction.getEgyptianFraction(2, 3)).containsExactly("1/2", "1/6");
        assertThat(EgyptianFraction.getEgyptianFraction(4, 13)).containsExactly("1/4", "1/18", "1/468");
    }

    @Test
    void handlesIntegerFractionsAndZeroNumerator() {
        assertThat(EgyptianFraction.getEgyptianFraction(3, 2)).containsExactly("1/1", "1/2");
        assertThat(EgyptianFraction.getEgyptianFraction(0, 7)).isEmpty();
    }
}
