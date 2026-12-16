package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class RgbHsvConversionTest {
    @Test
    void mainRunsAsAStandaloneSmokeCheck() {
        RgbHsvConversion.main(new String[0]);
        assertThat(RgbHsvConversion.hsvToRgb(234, 0.14, 0.88)).containsExactly(193, 196, 224);
    }

    @Test
    void convertsPrimaryColorsAndGrayscale() {
        assertThat(RgbHsvConversion.hsvToRgb(30, 1, 1)).containsExactly(255, 128, 0);
        assertThat(RgbHsvConversion.hsvToRgb(90, 1, 1)).containsExactly(128, 255, 0);
        assertThat(RgbHsvConversion.hsvToRgb(120, 1, 1)).containsExactly(0, 255, 0);
        assertThat(RgbHsvConversion.hsvToRgb(150, 1, 1)).containsExactly(0, 255, 128);
        assertThat(RgbHsvConversion.hsvToRgb(210, 1, 1)).containsExactly(0, 128, 255);
        assertThat(RgbHsvConversion.hsvToRgb(270, 1, 1)).containsExactly(128, 0, 255);
        assertThat(RgbHsvConversion.hsvToRgb(330, 1, 1)).containsExactly(255, 0, 128);
        assertThat(RgbHsvConversion.hsvToRgb(360, 1, 1)).containsExactly(255, 0, 0);
        assertThat(RgbHsvConversion.hsvToRgb(180, 0.5, 0.5)).containsExactly(64, 128, 128);
        assertThat(RgbHsvConversion.rgbToHsv(0, 0, 255)).containsExactly(240, 1, 1);
        assertThat(RgbHsvConversion.rgbToHsv(255, 0, 0)).containsExactly(0, 1, 1);
        assertThat(RgbHsvConversion.rgbToHsv(0, 255, 0)).containsExactly(120, 1, 1);
        assertThat(RgbHsvConversion.rgbToHsv(0, 0, 0)).containsExactly(0, 0, 0);
        assertThat(RgbHsvConversion.rgbToHsv(128, 128, 128)).containsExactly(0, 0, 128.0 / 255.0);
    }

    @Test
    void rejectsComponentsOutsideDocumentedRanges() {
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.hsvToRgb(-1, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.hsvToRgb(0, 1.1, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.hsvToRgb(0, -0.1, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.hsvToRgb(0, 0, -0.1));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.hsvToRgb(361, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.hsvToRgb(0, 0, 1.1));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.rgbToHsv(256, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.rgbToHsv(0, -1, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.rgbToHsv(-1, 0, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.rgbToHsv(0, 256, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.rgbToHsv(0, 0, -1));
        assertThatIllegalArgumentException().isThrownBy(() -> RgbHsvConversion.rgbToHsv(0, 0, 256));
    }
}
