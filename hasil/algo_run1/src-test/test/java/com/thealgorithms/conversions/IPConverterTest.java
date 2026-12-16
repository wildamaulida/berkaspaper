package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IPConverterTest {
    @Test
    void convertsIpv4ToPaddedBinaryAndBack() {
        String binaryAddress = "01111111.00000011.00000100.00000101";
        assertThat(IPConverter.ipToBinary("127.3.4.5")).isEqualTo(binaryAddress);
        assertThat(IPConverter.binaryToIP(binaryAddress)).isEqualTo("127.3.4.5");
        assertThat(IPConverter.ipToBinary("0.0.0.0")).isEqualTo("00000000.00000000.00000000.00000000");
    }
}
