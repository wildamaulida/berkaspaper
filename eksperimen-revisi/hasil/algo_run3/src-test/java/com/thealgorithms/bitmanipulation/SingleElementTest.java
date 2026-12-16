package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SingleElementTest {
    @Test
    void findsTheElementThatAppearsOnce() {
        assertThat(SingleElement.findSingleElement(new int[] {4, 1, 2, 1, 2})).isEqualTo(4);
        assertThat(SingleElement.findSingleElement(new int[] {-8, 3, 3})).isEqualTo(-8);
    }

    @Test
    void returnsZeroForAnEmptyArray() {
        assertThat(SingleElement.findSingleElement(new int[0])).isZero();
    }
}
