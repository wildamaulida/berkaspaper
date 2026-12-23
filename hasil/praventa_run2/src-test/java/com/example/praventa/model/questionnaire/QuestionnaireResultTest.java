package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class QuestionnaireResultTest {

    @Test
    void shouldInitializeFieldsFromConstructor() {
        // Arrange
        List<QuestionAnswer> answers = List.of(new QuestionAnswer("Question", true));

        // Act
        QuestionnaireResult result = new QuestionnaireResult("health", answers);

        // Assert
        assertEquals("health", result.getCategory());
        assertSame(answers, result.getQuestionAnswers());
    }

    @Test
    void shouldStoreFieldsAndAllowNullValues() {
        // Arrange
        QuestionnaireResult result = new QuestionnaireResult();
        List<QuestionAnswer> answers = List.of(new QuestionAnswer("Question", false));

        // Act
        result.setCategory("sleep");
        result.setQuestionAnswers(answers);

        // Assert
        assertEquals("sleep", result.getCategory());
        assertSame(answers, result.getQuestionAnswers());

        result.setCategory(null);
        result.setQuestionAnswers(null);

        assertNull(result.getCategory());
        assertNull(result.getQuestionAnswers());
    }
}
