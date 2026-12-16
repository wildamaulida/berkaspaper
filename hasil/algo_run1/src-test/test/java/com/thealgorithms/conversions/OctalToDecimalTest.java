package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class OctalToDecimalTest {
    @Test
    void convertsOctalStrings() {
        assertThat(OctalToDecimal.convertOctalToDecimal("123")).isEqualTo(83);
        assertThat(OctalToDecimal.convertOctalToDecimal("0")).isZero();
    }

    @Test
    void rejectsEmptyNullAndInvalidOctalValues() {
        assertThatIllegalArgumentException().isThrownBy(() -> OctalToDecimal.convertOctalToDecimal(null));
        assertThatIllegalArgumentException().isThrownBy(() -> OctalToDecimal.convertOctalToDecimal(""));
        assertThatIllegalArgumentException().isThrownBy(() -> OctalToDecimal.convertOctalToDecimal("18"));
        assertThatIllegalArgumentException().isThrownBy(() -> OctalToDecimal.convertOctalToDecimal("-1"));
    }
}
