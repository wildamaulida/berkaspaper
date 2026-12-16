package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.net.UnknownHostException;
import java.util.Map;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class MeasurementAndAddressConversionsBehaviorTest {

    @Test
    void cartesianAndPolarCoordinatesRoundTripAcrossQuadrants() {
        double[] polar = CoordinateConverter.cartesianToPolar(3, 4);
        assertThat(polar[0]).isCloseTo(5, within(1e-12));
        assertThat(polar[1]).isCloseTo(53.13010235415598, within(1e-10));
        double[] cartesian = CoordinateConverter.polarToCartesian(2, 180);
        assertThat(cartesian[0]).isCloseTo(-2, within(1e-12));
        assertThat(cartesian[1]).isCloseTo(0, within(1e-12));
        assertArrayEquals(new double[] {0, 0}, CoordinateConverter.cartesianToPolar(0, 0));
        double[] polarPoint = CoordinateConverter.polarToCartesian(4, 60);
        assertThat(polarPoint[0]).isCloseTo(2, within(1e-12));
        assertThat(polarPoint[1]).isCloseTo(2 * Math.sqrt(3), within(1e-12));
        assertThrows(IllegalArgumentException.class, () -> CoordinateConverter.cartesianToPolar(Double.POSITIVE_INFINITY, 0));
        assertThrows(IllegalArgumentException.class, () -> CoordinateConverter.polarToCartesian(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> CoordinateConverter.polarToCartesian(1, Double.NaN));
    }

    @Test
    void ipv4AndBinaryRepresentationsRoundTripWithOctetPadding() {
        String ip = "127.3.4.5";
        String binary = "01111111.00000011.00000100.00000101";
        assertThat(IPConverter.ipToBinary(ip)).isEqualTo(binary);
        assertThat(IPConverter.binaryToIP(binary)).isEqualTo(ip);
        assertThat(IPConverter.ipToBinary("0.0.0.0")).isEqualTo("00000000.00000000.00000000.00000000");
    }

    @Test
    void ipv4MapsToIpv6AndRejectsNonMappedIpv6WhenExtracting() throws Exception {
        assertThat(IPv6Converter.ipv4ToIpv6("192.0.2.128")).isEqualTo("::ffff:192.0.2.128");
        assertThrows(UnknownHostException.class, () -> IPv6Converter.ipv4ToIpv6(""));
        assertThrows(UnknownHostException.class, () -> IPv6Converter.ipv4ToIpv6("not-an-ip"));
        assertThrows(IllegalArgumentException.class, () -> IPv6Converter.ipv6ToIpv4("2001:db8::1"));
        assertThrows(UnknownHostException.class, () -> IPv6Converter.ipv6ToIpv4("not-an-ip"));
    }

    @Tag("suspected-bug")
    @Test
    void ipv6MappedAddressCanBeParsedAndExtracted() throws Exception {
        assertThat(IPv6Converter.ipv6ToIpv4("::ffff:192.0.2.1")).isEqualTo("192.0.2.1");
    }

    @Test
    void hsvToRgbProducesExpectedColorsAndValidatesEachComponent() {
        assertArrayEquals(new int[] {0, 0, 0}, RgbHsvConversion.hsvToRgb(0, 0, 0));
        assertArrayEquals(new int[] {255, 255, 255}, RgbHsvConversion.hsvToRgb(0, 0, 1));
        assertArrayEquals(new int[] {255, 0, 0}, RgbHsvConversion.hsvToRgb(0, 1, 1));
        assertArrayEquals(new int[] {255, 255, 0}, RgbHsvConversion.hsvToRgb(60, 1, 1));
        assertArrayEquals(new int[] {0, 255, 0}, RgbHsvConversion.hsvToRgb(120, 1, 1));
        assertArrayEquals(new int[] {0, 255, 255}, RgbHsvConversion.hsvToRgb(180, 1, 1));
        assertArrayEquals(new int[] {0, 0, 255}, RgbHsvConversion.hsvToRgb(240, 1, 1));
        assertArrayEquals(new int[] {255, 0, 255}, RgbHsvConversion.hsvToRgb(300, 1, 1));
        assertArrayEquals(new int[] {255, 0, 0}, RgbHsvConversion.hsvToRgb(360, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(-1, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(361, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(0, -0.1, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(0, 1.1, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(0, 0, -0.1));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.hsvToRgb(0, 0, 1.1));
    }

    @Test
    void rgbToHsvReturnsExpectedPrimariesAndValidatesChannels() {
        assertArrayEquals(new double[] {0, 0, 0}, RgbHsvConversion.rgbToHsv(0, 0, 0), 1e-12);
        assertArrayEquals(new double[] {0, 1, 1}, RgbHsvConversion.rgbToHsv(255, 0, 0), 1e-12);
        assertArrayEquals(new double[] {120, 1, 1}, RgbHsvConversion.rgbToHsv(0, 255, 0), 1e-12);
        assertArrayEquals(new double[] {240, 1, 1}, RgbHsvConversion.rgbToHsv(0, 0, 255), 1e-12);
        assertArrayEquals(new double[] {180, 0.5, 0.5}, RgbHsvConversion.rgbToHsv(64, 128, 128), 0.002);
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(-1, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(0, 256, 0));
        assertThrows(IllegalArgumentException.class, () -> RgbHsvConversion.rgbToHsv(0, 0, -1));
    }

    @Test
    void rgbHsvReferenceExamplesRemainConsistent() {
        RgbHsvConversion.main(new String[0]);
    }

    @ParameterizedTest
    @CsvSource({
        "30, 204, 153, 102",
        "90, 153, 204, 102",
        "150, 102, 204, 153",
        "210, 102, 153, 204",
        "270, 153, 102, 204",
        "330, 204, 102, 153"
    })
    void hsvToRgbInterpolatesWithinEachHueSector(double hue, int red, int green, int blue) {
        assertArrayEquals(new int[] {red, green, blue}, RgbHsvConversion.hsvToRgb(hue, 0.5, 0.8));
    }

    @ParameterizedTest
    @CsvSource({
        "200, 100, 50, 20, 0.75, 0.7843137254901961",
        "100, 200, 50, 100, 0.75, 0.7843137254901961",
        "50, 100, 200, 220, 0.75, 0.7843137254901961",
        "100, 100, 0, 60, 1, 0.39215686274509803",
        "0, 100, 100, 180, 1, 0.39215686274509803",
        "100, 0, 100, 300, 1, 0.39215686274509803"
    })
    void rgbToHsvSelectsDominantChannelAndResolvesTies(int red, int green, int blue, double hue, double saturation, double value) {
        assertArrayEquals(new double[] {hue, saturation, value}, RgbHsvConversion.rgbToHsv(red, green, blue), 1e-12);
    }

    @Test
    void temperatureScalesConvertStandardReferencePoints() {
        assertThat(TemperatureConverter.celsiusToFahrenheit(0)).isEqualTo(32);
        assertThat(TemperatureConverter.celsiusToFahrenheit(100)).isEqualTo(212);
        assertThat(TemperatureConverter.celsiusToKelvin(0)).isEqualTo(273.15);
        assertThat(TemperatureConverter.fahrenheitToCelsius(32)).isEqualTo(0);
        assertThat(TemperatureConverter.fahrenheitToCelsius(212)).isEqualTo(100);
        assertThat(TemperatureConverter.fahrenheitToKelvin(32)).isEqualTo(273.15);
        assertThat(TemperatureConverter.fahrenheitToKelvin(212)).isEqualTo(373.15);
        assertThat(TemperatureConverter.kelvinToCelsius(273.15)).isEqualTo(0);
        assertThat(TemperatureConverter.kelvinToCelsius(373.15)).isEqualTo(100);
        assertThat(TemperatureConverter.kelvinToFahrenheit(273.15)).isEqualTo(32);
        assertThat(TemperatureConverter.kelvinToFahrenheit(373.15)).isEqualTo(212);
    }

    @Test
    void timeConversionsUseDocumentedApproximateMonthAndYearAndValidateUnits() {
        assertThat(TimeConverter.convertTime(1, "hours", "minutes")).isEqualTo(60);
        assertThat(TimeConverter.convertTime(1, "days", "hours")).isEqualTo(24);
        assertThat(TimeConverter.convertTime(1, "months", "days")).isEqualTo(30.438);
        assertThat(TimeConverter.convertTime(1, "years", "days")).isEqualTo(365.25);
        assertThat(TimeConverter.convertTime(1.23456, "seconds", "seconds")).isEqualTo(1.235);
        assertThat(TimeConverter.convertTime(0, "WEEKS", "seconds")).isZero();
        assertThrows(IllegalArgumentException.class, () -> TimeConverter.convertTime(-1, "seconds", "minutes"));
        assertThrows(IllegalArgumentException.class, () -> TimeConverter.convertTime(1, null, "seconds"));
        assertThrows(IllegalArgumentException.class, () -> TimeConverter.convertTime(1, "centuries", "seconds"));
        assertThrows(IllegalArgumentException.class, () -> TimeConverter.convertTime(1, "seconds", "centuries"));
    }

    @Test
    void predefinedTemperatureConverterSupportsDirectInverseAndTransitivePaths() {
        UnitsConverter temperature = UnitConversions.TEMPERATURE;
        assertThat(temperature.convert("Celsius", "Fahrenheit", 100)).isCloseTo(212, within(1e-10));
        assertThat(temperature.convert("Fahrenheit", "Celsius", 32)).isCloseTo(0, within(1e-10));
        assertThat(temperature.convert("Celsius", "Kelvin", 0)).isCloseTo(273.15, within(1e-10));
        assertThat(temperature.convert("Rankine", "Celsius", 491.67)).isCloseTo(0, within(1e-10));
        assertThat(temperature.availableUnits()).contains("Celsius", "Fahrenheit", "Kelvin", "Rankine");
    }

    @Test
    void customUnitsConverterBuildsInverseAndComposedConversions() {
        UnitsConverter converter = new UnitsConverter(Map.of(
            Pair.of("A", "B"), new AffineConverter(2, 1),
            Pair.of("B", "C"), new AffineConverter(3, -1)
        ));
        assertThat(converter.convert("A", "B", 3)).isEqualTo(7);
        assertThat(converter.convert("C", "A", 26)).isCloseTo(4, within(1e-12));
        assertThat(converter.availableUnits()).containsExactlyInAnyOrder("A", "B", "C");
        assertThrows(IllegalArgumentException.class, () -> converter.convert("A", "A", 5));
        assertThrows(java.util.NoSuchElementException.class, () -> converter.convert("A", "missing", 5));
    }
}
