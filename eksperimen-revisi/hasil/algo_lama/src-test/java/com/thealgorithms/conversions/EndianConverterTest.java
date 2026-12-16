package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class EndianConverterTest {
    @Test
    void shouldMatchJdkByteReversalAndBeItsOwnInverse() {
        for (int value : new int[] {0, 1, 0x12345678, -1, Integer.MIN_VALUE}) {
            int reversed = Integer.reverseBytes(value);
            assertThat(EndianConverter.bigToLittleEndian(value)).isEqualTo(reversed);
            assertThat(EndianConverter.littleToBigEndian(value)).isEqualTo(reversed);
            assertThat(EndianConverter.littleToBigEndian(reversed)).isEqualTo(value);
        }
    }
}
