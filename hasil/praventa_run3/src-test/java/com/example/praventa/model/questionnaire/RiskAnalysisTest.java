package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RiskAnalysisTest {

    @Test
    void shouldStoreRiskAndChartListsFromConstructor() {
        RiskData risk = new RiskData("Diabetes", 12.5, "#112233");
        List<RiskData> risks = List.of(risk);
        List<Integer> chartValues = List.of(0, 25, 100);

        RiskAnalysis analysis = new RiskAnalysis(risks, chartValues);

        assertThat(analysis.getRisks()).containsExactly(risk);
        assertThat(analysis.getChartValues()).containsExactly(0, 25, 100);
    }

    @Test
    void shouldExposeValuesSetThroughAccessors() {
        RiskAnalysis analysis = new RiskAnalysis();
        List<RiskData> risks = List.of(new RiskData("Hipertensi", 0, "#000000"));
        List<Integer> chartValues = List.of(-1, Integer.MAX_VALUE);
        analysis.setRisks(risks);
        analysis.setChartValues(chartValues);

        assertThat(analysis.getRisks()).isSameAs(risks);
        assertThat(analysis.getChartValues()).isSameAs(chartValues);
    }
}
