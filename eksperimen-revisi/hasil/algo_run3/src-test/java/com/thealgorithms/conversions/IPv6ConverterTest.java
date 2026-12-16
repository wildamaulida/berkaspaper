package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.net.UnknownHostException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class IPv6ConverterTest {

    @Test
    @Tag("suspected-bug")
    void mapsIpv4AddressesToIpv6AndBack() throws UnknownHostException {
        String mapped = IPv6Converter.ipv4ToIpv6("192.0.2.128");
        assertThat(mapped).isEqualTo("::ffff:192.0.2.128");
        assertThat(IPv6Converter.ipv6ToIpv4(mapped)).isEqualTo("192.0.2.128");
    }

    @Test
    void rejectsEmptyIpv4AndNonMappedIpv6Addresses() {
        assertThatThrownBy(() -> IPv6Converter.ipv4ToIpv6(""))
            .isInstanceOf(UnknownHostException.class);
        assertThatThrownBy(() -> IPv6Converter.ipv6ToIpv4("::1"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void formatsIpv4AddressesWithZeroAndThreeDigitOctets() throws UnknownHostException {
        assertThat(IPv6Converter.ipv4ToIpv6("203.0.113.7")).isEqualTo("::ffff:203.0.113.7");
        assertThatThrownBy(() -> IPv6Converter.ipv4ToIpv6(null)).isInstanceOf(UnknownHostException.class);
    }
}
