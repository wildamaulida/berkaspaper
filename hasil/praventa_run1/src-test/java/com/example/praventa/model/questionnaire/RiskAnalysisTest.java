package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RiskAnalysisTest {

    @Test
    void shouldRetainRiskAndChartListsFromConstructor() {
        // Arrange
        RiskData risk = new RiskData("Diabetes", 25.0, "#ff0000");
        List<RiskData> risks = List.of(risk);
        List<Integer> chartValues = List.of(25, 50, 75);

        // Act
        RiskAnalysis analysis = new RiskAnalysis(risks, chartValues);

        // Assert
        assertThat(analysis.getRisks()).containsExactly(risk);
        assertThat(analysis.getChartValues()).containsExactly(25, 50, 75);
    }

    @Test
    void shouldReplaceRiskAndChartLists() {
        // Arrange
        RiskAnalysis analysis = new RiskAnalysis();
        List<RiskData> risks = List.of(new RiskData("Jantung", 10.5, "#00ff00"));
        List<Integer> chartValues = List.of(0, 10, 20);

        // Act
        analysis.setRisks(risks);
        analysis.setChartValues(chartValues);

        // Assert
        assertThat(analysis.getRisks()).isSameAs(risks);
        assertThat(analysis.getChartValues()).isSameAs(chartValues);
    }

    @Test
    void shouldAllowNullAndEmptyLists() {
        // Arrange
        RiskAnalysis analysis = new RiskAnalysis(List.of(), List.of());

        // Act
        analysis.setRisks(null);
        analysis.setChartValues(null);

        // Assert
        assertThat(analysis.getRisks()).isNull();
        assertThat(analysis.getChartValues()).isNull();
    }
}
