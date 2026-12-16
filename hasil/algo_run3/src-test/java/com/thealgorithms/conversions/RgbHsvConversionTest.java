package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class RgbHsvConversionTest {

    @Test
    void convertsPrimaryColorsAndAchromaticValues() {
        assertThat(RgbHsvConversion.hsvToRgb(120, 1, 1)).containsExactly(0, 255, 0);
        assertThat(RgbHsvConversion.hsvToRgb(0, 0, 0.5)).containsExactly(128, 128, 128);
        assertThat(RgbHsvConversion.rgbToHsv(0, 0, 255)).containsExactly(240.0, 1.0, 1.0);
        assertThat(RgbHsvConversion.rgbToHsv(128, 128, 128)).containsExactly(0.0, 0.0, 128.0 / 255.0);
    }

    @Test
    void rejectsComponentsOutsideTheirDomains() {
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(-1, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(361, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(0, 1.1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(0, -0.1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(0, 0, -0.1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.hsvToRgb(0, 0, 1.1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.rgbToHsv(256, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.rgbToHsv(-1, 0, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.rgbToHsv(0, -1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.rgbToHsv(0, 256, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.rgbToHsv(0, 0, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> RgbHsvConversion.rgbToHsv(0, 0, 256)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void convertsEveryHueSectionAndDominantRgbChannel() {
        assertThat(RgbHsvConversion.hsvToRgb(0, 1, 1)).containsExactly(255, 0, 0);
        assertThat(RgbHsvConversion.hsvToRgb(60, 1, 1)).containsExactly(255, 255, 0);
        assertThat(RgbHsvConversion.hsvToRgb(180, 1, 1)).containsExactly(0, 255, 255);
        assertThat(RgbHsvConversion.hsvToRgb(240, 1, 1)).containsExactly(0, 0, 255);
        assertThat(RgbHsvConversion.hsvToRgb(300, 1, 1)).containsExactly(255, 0, 255);
        assertThat(RgbHsvConversion.hsvToRgb(360, 1, 1)).containsExactly(255, 0, 0);

        assertThat(RgbHsvConversion.rgbToHsv(255, 0, 0)).containsExactly(0.0, 1.0, 1.0);
        assertThat(RgbHsvConversion.rgbToHsv(0, 255, 0)).containsExactly(120.0, 1.0, 1.0);
        assertThat(RgbHsvConversion.rgbToHsv(255, 255, 0)).containsExactly(60.0, 1.0, 1.0);
    }

    @Test
    void runsTheDocumentedConversionExamples() {
        assertThatCode(() -> RgbHsvConversion.main(new String[0])).doesNotThrowAnyException();
    }
}
