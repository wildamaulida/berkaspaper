package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SingleElementTest {
    @Test
    void findsTheUnpairedElementIncludingAtArrayBoundaries() {
        assertThat(SingleElement.findSingleElement(new int[] {2, 3, 5, 2, 3})).isEqualTo(5);
        assertThat(SingleElement.findSingleElement(new int[] {-9})).isEqualTo(-9);
        assertThat(SingleElement.findSingleElement(new int[0])).isZero();
    }
}
