package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BinaryToOctalTest {
    @Test
    void convertsBinaryGroupsToOctal() {
        assertThat(BinaryToOctal.convertBinaryToOctal(101010)).isEqualTo("52");
        assertThat(BinaryToOctal.convertBinaryToOctal(0)).isEqualTo("0");
        assertThat(BinaryToOctal.convertBinaryToOctal(1)).isEqualTo("1");
    }

    @Test
    void rejectsInvalidBinaryDigits() {
        assertThatIllegalArgumentException().isThrownBy(() -> BinaryToOctal.convertBinaryToOctal(102));
    }
}
