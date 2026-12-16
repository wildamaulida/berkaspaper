package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AnytoAnyTest {

    @Test
    void convertsBetweenSupportedSingleDigitRadices() {
        assertThat(AnytoAny.convertBase(1011, 2, 10)).isEqualTo(11);
        assertThat(AnytoAny.convertBase(255, 10, 8)).isEqualTo(377);
        assertThat(AnytoAny.convertBase(0, 3, 5)).isZero();
    }

    @Test
    void rejectsRadicesOutsideTwoThroughTen() {
        assertThatThrownBy(() -> AnytoAny.convertBase(10, 1, 2)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AnytoAny.convertBase(10, 2, 11)).isInstanceOf(IllegalArgumentException.class);
    }
}
