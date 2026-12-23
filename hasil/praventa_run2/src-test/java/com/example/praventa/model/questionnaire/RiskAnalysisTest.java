package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class RiskAnalysisTest {

    @Test
    void shouldInitializeListsFromConstructor() {
        // Arrange
        List<RiskData> risks = List.of(new RiskData("diabetes", 0.2, "blue"));
        List<Integer> chartValues = List.of(20, 80);

        // Act
        RiskAnalysis analysis = new RiskAnalysis(risks, chartValues);

        // Assert
        assertSame(risks, analysis.getRisks());
        assertSame(chartValues, analysis.getChartValues());
    }

    @Test
    void shouldStoreListsAndAllowNullValues() {
        // Arrange
        RiskAnalysis analysis = new RiskAnalysis();
        List<RiskData> risks = List.of(new RiskData("heart", 0.7, "red"));
        List<Integer> chartValues = List.of(70, 30);

        // Act
        analysis.setRisks(risks);
        analysis.setChartValues(chartValues);

        // Assert
        assertSame(risks, analysis.getRisks());
        assertSame(chartValues, analysis.getChartValues());

        analysis.setRisks(null);
        analysis.setChartValues(null);

        assertNull(analysis.getRisks());
        assertNull(analysis.getChartValues());
    }
}
