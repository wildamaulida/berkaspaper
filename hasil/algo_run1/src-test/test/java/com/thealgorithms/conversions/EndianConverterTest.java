package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EndianConverterTest {
    @Test
    void reversesByteOrderInEitherDirection() {
        assertThat(EndianConverter.bigToLittleEndian(0x12345678)).isEqualTo(0x78563412);
        assertThat(EndianConverter.littleToBigEndian(0x78563412)).isEqualTo(0x12345678);
        assertThat(EndianConverter.bigToLittleEndian(0)).isZero();
    }
}
