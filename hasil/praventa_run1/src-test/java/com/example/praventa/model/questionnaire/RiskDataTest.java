package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class RiskDataTest {

    @ParameterizedTest
    @ValueSource(doubles = {Double.NEGATIVE_INFINITY, -1.0, 0.0, 0.25, Double.MAX_VALUE,
            Double.POSITIVE_INFINITY})
    void shouldPreservePercentageAcrossNumericBoundaries(double percentage) {
        // Arrange & Act
        RiskData risk = new RiskData("Risiko", percentage, "#123456");

        // Assert
        assertThat(risk.getPercentage()).isEqualTo(percentage);
    }

    @Test
    void shouldExposeNameAndColorFromConstructor() {
        // Arrange & Act
        RiskData risk = new RiskData("Diabetes", 12.5, "merah");

        // Assert
        assertThat(risk.getName()).isEqualTo("Diabetes");
        assertThat(risk.getColor()).isEqualTo("merah");
        assertThat(risk.getPercentage()).isEqualTo(12.5);
    }

    @Test
    void shouldUseNullTextAndZeroPercentageInDefaultConstructor() {
        // Arrange & Act
        RiskData risk = new RiskData();

        // Assert
        assertThat(risk.getName()).isNull();
        assertThat(risk.getColor()).isNull();
        assertThat(risk.getPercentage()).isZero();
    }
}
