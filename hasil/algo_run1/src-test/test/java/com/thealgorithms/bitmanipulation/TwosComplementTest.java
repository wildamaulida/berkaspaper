package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class TwosComplementTest {
    @Test
    void computesTwoComplementAndPropagatesCarry() {
        assertThat(TwosComplement.twosComplement("0101")).isEqualTo("1011");
        assertThat(TwosComplement.twosComplement("0001")).isEqualTo("1111");
        assertThat(TwosComplement.twosComplement("1111")).isEqualTo("0001");
        assertThat(TwosComplement.twosComplement("0000")).isEqualTo("10000");
    }

    @Test
    void rejectsEmptyAndNonBinaryStrings() {
        assertThatIllegalArgumentException().isThrownBy(() -> TwosComplement.twosComplement(""));
        assertThatIllegalArgumentException().isThrownBy(() -> TwosComplement.twosComplement("10x"));
    }
}
