package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IsEvenTest {
    @Test
    void checksParityForPositiveNegativeAndZeroValues() {
        assertThat(IsEven.isEven(0)).isTrue();
        assertThat(IsEven.isEven(6)).isTrue();
        assertThat(IsEven.isEven(7)).isFalse();
        assertThat(IsEven.isEven(-8)).isTrue();
        assertThat(IsEven.isEven(-3)).isFalse();
    }
}
