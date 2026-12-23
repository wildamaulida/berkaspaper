package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RiskDataTest {

    @Test
    void shouldExposeRiskValuesFromConstructor() {
        RiskData risk = new RiskData("Diabetes", 72.25, "#abcdef");

        assertThat(risk.getName()).isEqualTo("Diabetes");
        assertThat(risk.getPercentage()).isEqualTo(72.25);
        assertThat(risk.getColor()).isEqualTo("#abcdef");
    }

    @Test
    void shouldUseJavaDefaultsForNoArgumentConstructor() {
        RiskData risk = new RiskData();

        assertThat(risk.getName()).isNull();
        assertThat(risk.getPercentage()).isZero();
        assertThat(risk.getColor()).isNull();
    }
}
