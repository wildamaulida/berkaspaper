package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class QuestionAnswerTest {

    @Test
    void shouldRoundTripQuestionText() {
        // Arrange
        QuestionAnswer answer = new QuestionAnswer();

        // Act
        answer.setQuestion("Apakah Anda rutin berolahraga?");

        // Assert
        assertThat(answer.getQuestion()).isEqualTo("Apakah Anda rutin berolahraga?");
    }

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    void shouldRoundTripAnswerValue(boolean value) {
        // Arrange
        QuestionAnswer answer = new QuestionAnswer();

        // Act
        answer.setAnswer(value);

        // Assert
        assertThat(answer.isAnswer()).isEqualTo(value);
    }

    @Test
    void shouldInitializeWithFalseAnswer() {
        // Arrange & Act
        QuestionAnswer answer = new QuestionAnswer();

        // Assert
        assertThat(answer.getQuestion()).isNull();
        assertThat(answer.isAnswer()).isFalse();
    }

    @Test
    void shouldInitializeFromConstructorValues() {
        // Arrange & Act
        QuestionAnswer answer = new QuestionAnswer("Pertanyaan", true);

        // Assert
        assertThat(answer.getQuestion()).isEqualTo("Pertanyaan");
        assertThat(answer.isAnswer()).isTrue();
    }
}
