package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class OnesComplementTest {
    @Test
    void complementsEachDigitAndPreservesStringWidth() {
        assertThat(OnesComplement.onesComplement("1010")).isEqualTo("0101");
        assertThat(OnesComplement.onesComplement("000")).isEqualTo("111");
        assertThat(OnesComplement.onesComplement("1")).isEqualTo("0");
    }

    @Test
    void rejectsNullEmptyAndNonBinaryStrings() {
        assertThatIllegalArgumentException().isThrownBy(() -> OnesComplement.onesComplement(null));
        assertThatIllegalArgumentException().isThrownBy(() -> OnesComplement.onesComplement(""));
        assertThatIllegalArgumentException().isThrownBy(() -> OnesComplement.onesComplement("10a"));
    }
}
