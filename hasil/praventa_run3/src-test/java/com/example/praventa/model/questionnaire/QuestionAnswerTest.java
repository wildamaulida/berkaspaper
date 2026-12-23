package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class QuestionAnswerTest {

    @Test
    void shouldStoreQuestionAndAnswerFromConstructor() {
        QuestionAnswer answer = new QuestionAnswer("Apakah rutin berolahraga?", true);

        assertThat(answer.getQuestion()).isEqualTo("Apakah rutin berolahraga?");
        assertThat(answer.isAnswer()).isTrue();
    }

    @Test
    void shouldExposeValuesSetThroughAccessors() {
        QuestionAnswer answer = new QuestionAnswer();
        answer.setQuestion("Apakah merokok?");
        answer.setAnswer(false);

        assertThat(answer.getQuestion()).isEqualTo("Apakah merokok?");
        assertThat(answer.isAnswer()).isFalse();
    }
}
