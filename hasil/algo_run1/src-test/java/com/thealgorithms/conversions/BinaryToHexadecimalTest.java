package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BinaryToHexadecimalTest {
    @Test
    void convertsBinaryValuesToUppercaseHexadecimal() {
        assertThat(BinaryToHexadecimal.binToHex(11010110)).isEqualTo("D6");
        assertThat(BinaryToHexadecimal.binToHex(1010)).isEqualTo("A");
        assertThat(BinaryToHexadecimal.binToHex(0)).isEqualTo("0");
    }

    @Test
    void rejectsDigitsOutsideBinaryAlphabet() {
        assertThatIllegalArgumentException().isThrownBy(() -> BinaryToHexadecimal.binToHex(102));
    }
}
