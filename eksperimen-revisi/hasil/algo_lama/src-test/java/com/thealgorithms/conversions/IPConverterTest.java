package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class IPConverterTest {
    @Test
    void shouldConvertIpv4ToPaddedBinaryAndBack() {
        String ip = "127.3.4.5";
        String binary = "01111111.00000011.00000100.00000101";
        assertThat(IPConverter.ipToBinary(ip)).isEqualTo(binary);
        assertThat(IPConverter.binaryToIP(binary)).isEqualTo(ip);
        assertThat(IPConverter.ipToBinary("0.0.0.0")).isEqualTo("00000000.00000000.00000000.00000000");
        assertThat(IPConverter.ipToBinary("255.255.255.255")).isEqualTo("11111111.11111111.11111111.11111111");
    }

    @Test
    void shouldPropagateParsingErrorsForInvalidInput() {
        assertThatThrownBy(() -> IPConverter.ipToBinary("1.a.3.4"))
            .isInstanceOf(NumberFormatException.class);
        assertThatThrownBy(() -> IPConverter.binaryToIP("00000001.x"))
            .isInstanceOf(NumberFormatException.class);
        assertThatThrownBy(() -> IPConverter.ipToBinary(null))
            .isInstanceOf(NullPointerException.class);
    }
}
