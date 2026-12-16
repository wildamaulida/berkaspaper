package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class OctalToHexadecimalTest {
    @Test
    void convertsOctalToDecimalAndHexadecimal() {
        assertThat(OctalToHexadecimal.octalToDecimal("123")).isEqualTo(83);
        assertThat(OctalToHexadecimal.decimalToHexadecimal(255)).isEqualTo("FF");
        assertThat(OctalToHexadecimal.decimalToHexadecimal(0)).isEqualTo("0");
    }

    @Test
    void rejectsInvalidOctalDigits() {
        assertThatIllegalArgumentException().isThrownBy(() -> OctalToHexadecimal.octalToDecimal(null));
        assertThatIllegalArgumentException().isThrownBy(() -> OctalToHexadecimal.octalToDecimal("8"));
        assertThatIllegalArgumentException().isThrownBy(() -> OctalToHexadecimal.octalToDecimal(""));
    }
}
