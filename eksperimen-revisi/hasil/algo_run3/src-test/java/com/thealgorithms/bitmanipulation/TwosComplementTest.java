package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class TwosComplementTest {
    @Test
    void complementsBinaryValuesAndCarriesAcrossTrailingOnes() {
        assertThat(TwosComplement.twosComplement("1010")).isEqualTo("0110");
        assertThat(TwosComplement.twosComplement("0001")).isEqualTo("1111");
        assertThat(TwosComplement.twosComplement("111")).isEqualTo("001");
        assertThat(TwosComplement.twosComplement("0")).isEqualTo("10");
    }

    @Test
    void rejectsEmptyAndNonBinaryInputs() {
        assertThatThrownBy(() -> TwosComplement.twosComplement("")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TwosComplement.twosComplement("10a1")).isInstanceOf(IllegalArgumentException.class);
    }
}
