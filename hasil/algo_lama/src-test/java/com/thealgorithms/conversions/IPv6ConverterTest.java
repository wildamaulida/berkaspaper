package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.net.UnknownHostException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class IPv6ConverterTest {
    @Test
    void shouldFormatMappedIpv6FromIpv4() throws UnknownHostException {
        assertThat(IPv6Converter.ipv4ToIpv6("192.0.2.128")).isEqualTo("::ffff:192.0.2.128");
        assertThat(IPv6Converter.ipv4ToIpv6("0.0.0.0")).isEqualTo("::ffff:0.0.0.0");
    }

    @Test
    void shouldRejectEmptyAndNonMappedAddresses() throws UnknownHostException {
        assertThatThrownBy(() -> IPv6Converter.ipv4ToIpv6(""))
            .isInstanceOf(UnknownHostException.class).hasMessage("IPv4 address is empty.");
        assertThatThrownBy(() -> IPv6Converter.ipv6ToIpv4("2001:db8::1"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Not a valid IPv6-mapped IPv4 address.");
    }

    @Tag("suspected-bug")
    @Test
    void shouldExtractIpv4FromAnAddressProducedByTheForwardConversion() throws UnknownHostException {
        String mapped = IPv6Converter.ipv4ToIpv6("192.0.2.128");
        assertThat(IPv6Converter.ipv6ToIpv4(mapped)).isEqualTo("192.0.2.128");
    }

    @Test
    void shouldCharacterizeJdkMappedAddressNormalization() throws UnknownHostException {
        assertThatThrownBy(() -> IPv6Converter.ipv6ToIpv4("::ffff:192.0.2.128"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Not a valid IPv6-mapped IPv4 address.");
    }
}
