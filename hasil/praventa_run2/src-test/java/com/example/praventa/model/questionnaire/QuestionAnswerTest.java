package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class QuestionAnswerTest {

    @Test
    void shouldDefaultQuestionToNullAndAnswerToFalse() {
        // Arrange & Act
        QuestionAnswer answer = new QuestionAnswer();

        // Assert
        assertNull(answer.getQuestion());
        assertEquals(false, answer.isAnswer());
    }

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    void shouldStoreQuestionAndAnswer(boolean value) {
        // Arrange
        QuestionAnswer answer = new QuestionAnswer();

        // Act
        answer.setQuestion("Do you exercise?");
        answer.setAnswer(value);

        // Assert
        assertEquals("Do you exercise?", answer.getQuestion());
        assertEquals(value, answer.isAnswer());
    }

    @Test
    void shouldInitializeFromConstructor() {
        // Arrange & Act
        QuestionAnswer answer = new QuestionAnswer("Do you smoke?", true);

        // Assert
        assertEquals("Do you smoke?", answer.getQuestion());
        assertEquals(true, answer.isAnswer());
    }
}
