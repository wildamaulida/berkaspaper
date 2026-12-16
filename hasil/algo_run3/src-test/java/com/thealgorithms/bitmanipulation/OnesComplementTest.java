package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class OnesComplementTest {
    @Test
    void complementsEachBitWithoutChangingStringWidth() {
        assertThat(OnesComplement.onesComplement("1010")).isEqualTo("0101");
        assertThat(OnesComplement.onesComplement("0")).isEqualTo("1");
        assertThat(OnesComplement.onesComplement("111")).isEqualTo("000");
    }

    @Test
    void rejectsNullEmptyAndNonBinaryStrings() {
        assertThatThrownBy(() -> OnesComplement.onesComplement(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OnesComplement.onesComplement("")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OnesComplement.onesComplement("10x1")).isInstanceOf(IllegalArgumentException.class);
    }
}
