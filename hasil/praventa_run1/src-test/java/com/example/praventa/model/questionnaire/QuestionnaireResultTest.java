package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class QuestionnaireResultTest {

    @Test
    void shouldRetainCategoryAndAnswersFromConstructor() {
        // Arrange
        QuestionAnswer first = new QuestionAnswer("A", true);
        QuestionAnswer second = new QuestionAnswer("B", false);
        List<QuestionAnswer> answers = List.of(first, second);

        // Act
        QuestionnaireResult result = new QuestionnaireResult("Kesehatan", answers);

        // Assert
        assertThat(result.getCategory()).isEqualTo("Kesehatan");
        assertThat(result.getQuestionAnswers()).containsExactly(first, second);
    }

    @Test
    void shouldReplaceCategoryAndAnswerList() {
        // Arrange
        QuestionnaireResult result = new QuestionnaireResult();
        List<QuestionAnswer> answers = List.of(new QuestionAnswer("Baru", true));

        // Act
        result.setCategory("Tidur");
        result.setQuestionAnswers(answers);

        // Assert
        assertThat(result.getCategory()).isEqualTo("Tidur");
        assertThat(result.getQuestionAnswers()).isSameAs(answers);
    }

    @Test
    void shouldAllowEmptyAndNullValues() {
        // Arrange
        QuestionnaireResult result = new QuestionnaireResult("Kesehatan", List.of());

        // Act
        result.setCategory(null);
        result.setQuestionAnswers(null);

        // Assert
        assertThat(result.getCategory()).isNull();
        assertThat(result.getQuestionAnswers()).isNull();
    }
}
