package com.example.praventa.model.users;

import com.example.praventa.model.questionnaire.QuestionnaireResult;
import com.example.praventa.model.questionnaire.RiskAnalysis;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class UserTest {

    @Test
    void shouldInitializeQuestionnaireResultsAndConstructorFields() {
        User user = new User(7, "rani", "rani@example.test", "user", "profile.png", "0812");

        assertThat(user.getId()).isEqualTo(7);
        assertThat(user.getUsername()).isEqualTo("rani");
        assertThat(user.getEmail()).isEqualTo("rani@example.test");
        assertThat(user.getRole()).isEqualTo("user");
        assertThat(user.getProfilePicture()).isEqualTo("profile.png");
        assertThat(user.getPhoneNumber()).isEqualTo("0812");
        assertThat(user.getValidasi()).isEqualTo("belum");
        assertThat(user.getQuestionnaireResults()).isEmpty();
    }

    @Test
    void shouldExposeAssignedFieldsAndNestedCollections() {
        User user = new User();
        PersonalData personalData = new PersonalData();
        LifestyleData lifestyleData = new LifestyleData();
        List<FamilyDiseaseHistory> familyHistory = List.of(new FamilyDiseaseHistory());
        List<PersonalDisease> diseases = List.of(new PersonalDisease());
        List<QuestionnaireResult> results = List.of(new QuestionnaireResult());
        RiskAnalysis riskAnalysis = new RiskAnalysis();
        user.setId(-2);
        user.setUsername("nina");
        user.setPassword("secret");
        user.setEmail("nina@example.test");
        user.setRole("admin");
        user.setValidasi("sudah");
        user.setProfilePicture("avatar.png");
        user.setPhoneNumber("0813");
        user.setPersonalData(personalData);
        user.setLifestyleData(lifestyleData);
        user.setFamilyDiseaseHistoryList(familyHistory);
        user.setPersonalDiseases(diseases);
        user.setQuestionnaireResults(results);
        user.setRecommendation("Rekomendasi Makan\n- Buah");
        user.setRiskAnalysis(riskAnalysis);

        assertThat(user.getId()).isEqualTo(-2);
        assertThat(user.getUsername()).isEqualTo("nina");
        assertThat(user.getPassword()).isEqualTo("secret");
        assertThat(user.getEmail()).isEqualTo("nina@example.test");
        assertThat(user.getRole()).isEqualTo("admin");
        assertThat(user.getValidasi()).isEqualTo("sudah");
        assertThat(user.getProfilePicture()).isEqualTo("avatar.png");
        assertThat(user.getPhoneNumber()).isEqualTo("0813");
        assertThat(user.getPersonalData()).isSameAs(personalData);
        assertThat(user.getLifestyleData()).isSameAs(lifestyleData);
        assertThat(user.getFamilyDiseaseHistoryList()).isSameAs(familyHistory);
        assertThat(user.getPersonalDiseases()).isSameAs(diseases);
        assertThat(user.getQuestionnaireResults()).isSameAs(results);
        assertThat(user.getRecommendation()).isEqualTo("Rekomendasi Makan\n- Buah");
        assertThat(user.getRiskAnalysis()).isSameAs(riskAnalysis);
    }

    @Test
    void shouldAppendQuestionnaireResult() {
        User user = new User();
        QuestionnaireResult result = new QuestionnaireResult();

        user.addQuestionnaireResult(result);

        assertThat(user.getQuestionnaireResults()).containsExactly(result);
    }

    @Test
    void shouldReturnNoRecommendationsWhenTextIsNull() {
        User user = new User();

        assertThat(user.getFoodRecommendations()).isEmpty();
        assertThat(user.getSleepRecommendations()).isEmpty();
        assertThat(user.getActivityRecommendations()).isEmpty();
    }

    @ParameterizedTest
    @EmptySource
    void shouldReturnNoRecommendationsWhenTextIsEmpty(String recommendation) {
        User user = new User();
        user.setRecommendation(recommendation);

        assertThat(user.getFoodRecommendations()).isEmpty();
        assertThat(user.getSleepRecommendations()).isEmpty();
        assertThat(user.getActivityRecommendations()).isEmpty();
    }

    @Test
    void shouldReturnOnlyBulletsFromRequestedRecommendationSection() {
        User user = new User();
        user.setRecommendation("""
                Pembuka
                Rekomendasi Makan
                 - Sayur
                Catatan
                - Buah
                Rekomendasi Tidur
                - Tidur cukup
                Rekomendasi Aktivitas
                - Berjalan
                """);

        assertThat(user.getFoodRecommendations()).containsExactly("- Sayur", "- Buah");
        assertThat(user.getSleepRecommendations()).containsExactly("- Tidur cukup");
        assertThat(user.getActivityRecommendations()).containsExactly("- Berjalan");
    }
}
