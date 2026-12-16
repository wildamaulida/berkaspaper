package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class AnytoAnyTest {
    @Test
    void convertsValidBaseNumbersAndZero() {
        assertThat(AnytoAny.convertBase(1011, 2, 10)).isEqualTo(11);
        assertThat(AnytoAny.convertBase(52, 8, 2)).isEqualTo(101010);
        assertThat(AnytoAny.convertBase(0, 10, 2)).isZero();
    }

    @Test
    void rejectsBasesOutsideTwoThroughTen() {
        assertThatIllegalArgumentException().isThrownBy(() -> AnytoAny.convertBase(10, 1, 2));
        assertThatIllegalArgumentException().isThrownBy(() -> AnytoAny.convertBase(10, 2, 11));
        assertThatIllegalArgumentException().isThrownBy(() -> AnytoAny.convertBase(10, 11, 2));
        assertThatIllegalArgumentException().isThrownBy(() -> AnytoAny.convertBase(10, 2, 1));
    }
}
