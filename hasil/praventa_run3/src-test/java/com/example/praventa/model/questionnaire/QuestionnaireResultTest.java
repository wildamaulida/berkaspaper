package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class QuestionnaireResultTest {

    @Test
    void shouldStoreCategoryAndAnswersFromConstructor() {
        QuestionAnswer answer = new QuestionAnswer("Pertanyaan", true);
        List<QuestionAnswer> answers = List.of(answer);

        QuestionnaireResult result = new QuestionnaireResult("Kesehatan", answers);

        assertThat(result.getCategory()).isEqualTo("Kesehatan");
        assertThat(result.getQuestionAnswers()).containsExactly(answer);
    }

    @Test
    void shouldExposeValuesSetThroughAccessors() {
        QuestionnaireResult result = new QuestionnaireResult();
        List<QuestionAnswer> answers = List.of(new QuestionAnswer("Lainnya", false));
        result.setCategory("Aktivitas");
        result.setQuestionAnswers(answers);

        assertThat(result.getCategory()).isEqualTo("Aktivitas");
        assertThat(result.getQuestionAnswers()).isSameAs(answers);
    }
}
