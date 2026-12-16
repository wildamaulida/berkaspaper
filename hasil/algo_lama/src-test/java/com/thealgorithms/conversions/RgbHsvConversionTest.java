package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class RgbHsvConversionTest {
    @Test
    void shouldMatchKnownColorValuesAndRoundTripRgb() {
        assertThat(RgbHsvConversion.hsvToRgb(0.0, 1.0, 1.0)).containsExactly(255, 0, 0);
        assertThat(RgbHsvConversion.hsvToRgb(240.0, 1.0, 1.0)).containsExactly(0, 0, 255);
        assertThat(RgbHsvConversion.rgbToHsv(255, 255, 0)).containsExactly(60.0, 1.0, 1.0);

        for (int[] rgb : new int[][] {{0, 0, 0}, {255, 255, 255}, {12, 150, 231}, {255, 0, 128}}) {
            double[] hsv = RgbHsvConversion.rgbToHsv(rgb[0], rgb[1], rgb[2]);
            assertThat(RgbHsvConversion.hsvToRgb(hsv[0], hsv[1], hsv[2])).containsExactly(rgb);
        }
    }

    @Test
    void shouldRejectOutOfRangeColorComponentsWithExactMessages() {
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(-1.0, 0.0, 0.0))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("hue should be between 0 and 360");
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(0.0, 2.0, 0.0))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("saturation should be between 0 and 1");
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(0.0, 0.0, -0.1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("value should be between 0 and 1");
        assertThatThrownBy(() -> RgbHsvConversion.rgbToHsv(256, 0, 0))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("red should be between 0 and 255");
    }

    @Tag("suspected-bug")
    @Test
    void shouldRejectNanAsAnOutOfRangeHue() {
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(Double.NaN, 0.5, 0.5))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldCharacterizeNanHueAsAnUnexpectedColor() {
        assertThat(RgbHsvConversion.hsvToRgb(Double.NaN, 0.5, 0.5)).containsExactly(128, 64, 0);
    }
}
