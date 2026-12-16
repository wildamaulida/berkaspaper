package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IsEvenTest {
    @Test
    void distinguishesEvenAndOddPositiveAndNegativeNumbers() {
        assertThat(IsEven.isEven(0)).isTrue();
        assertThat(IsEven.isEven(12)).isTrue();
        assertThat(IsEven.isEven(-12)).isTrue();
        assertThat(IsEven.isEven(7)).isFalse();
        assertThat(IsEven.isEven(-7)).isFalse();
    }
}
