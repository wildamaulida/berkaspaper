package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.net.UnknownHostException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class IPv6ConverterTest {
    @Test
    void mapsIpv4AddressesToIpv6() throws UnknownHostException {
        assertThat(IPv6Converter.ipv4ToIpv6("192.0.2.128")).isEqualTo("::ffff:192.0.2.128");
    }

    @Test
    @Tag("suspected-bug")
    void extractsIpv4FromMappedIpv6Address() throws UnknownHostException {
        assertThat(IPv6Converter.ipv6ToIpv4("::ffff:192.0.2.128")).isEqualTo("192.0.2.128");
    }

    @Test
    void rejectsEmptyInvalidAndNonMappedAddresses() {
        assertThatThrownBy(() -> IPv6Converter.ipv4ToIpv6(""))
            .isInstanceOf(UnknownHostException.class);
        assertThatThrownBy(() -> IPv6Converter.ipv6ToIpv4("not-an-address"))
            .isInstanceOf(UnknownHostException.class);
        assertThatIllegalArgumentException().isThrownBy(() -> IPv6Converter.ipv6ToIpv4("2001:db8::1"));
    }
}
