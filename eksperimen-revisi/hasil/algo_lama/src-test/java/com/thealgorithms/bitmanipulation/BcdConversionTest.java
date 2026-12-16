package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class BcdConversionTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 7, 42, 999, 1234, 4095, 9999})
    void decimalConversionsMatchDigitwiseOracle(int value) {
        int expectedBcd = 0;
        int remaining = value;
        int shift = 0;
        while (remaining > 0) {
            expectedBcd |= (remaining % 10) << (shift++ * 4);
            remaining /= 10;
        }
        assertThat(BcdConversion.decimalToBcd(value)).isEqualTo(expectedBcd);
        assertThat(BcdConversion.bcdToDecimal(expectedBcd)).isEqualTo(value);
    }

    @Test
    void bcdDecoderCoversEverySmallPackedValue() {
        for (int packed = 0; packed <= 4095; packed++) {
            int expected = 0;
            int multiplier = 1;
            int digits = packed;
            boolean valid = true;
            while (digits > 0) {
                int digit = digits & 0xF;
                if (digit > 9) {
                    valid = false;
                    break;
                }
                expected += digit * multiplier;
                multiplier *= 10;
                digits >>>= 4;
            }
            if (valid) {
                assertThat(BcdConversion.bcdToDecimal(packed)).isEqualTo(expected);
            } else {
                int invalidBcd = packed;
                assertThatThrownBy(() -> BcdConversion.bcdToDecimal(invalidBcd))
                    .isInstanceOf(IllegalArgumentException.class);
            }
        }
    }

    @Test
    void decimalEncoderRejectsValuesOutsideItsDocumentedRange() {
        for (int invalid : new int[] {-1, Integer.MIN_VALUE, 10_000, Integer.MAX_VALUE}) {
            assertThatThrownBy(() -> BcdConversion.decimalToBcd(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Value out of bounds for BCD representation: " + invalid);
        }
        assertThatThrownBy(() -> BcdConversion.bcdToDecimal(0xA))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Invalid BCD digit: 10");
    }
}
