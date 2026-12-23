package com.example.praventa.model.users;

import com.example.praventa.model.questionnaire.QuestionnaireResult;
import com.example.praventa.model.questionnaire.RiskAnalysis;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class UserTest {

    @Test
    void shouldRoundTripUserProfileAndHealthData() {
        // Arrange
        User user = new User();
        PersonalData personalData = new PersonalData();
        LifestyleData lifestyleData = new LifestyleData();
        List<FamilyDiseaseHistory> familyHistory = List.of(new FamilyDiseaseHistory());
        List<PersonalDisease> personalDiseases = List.of(new PersonalDisease());
        List<QuestionnaireResult> questionnaireResults = List.of(new QuestionnaireResult());
        RiskAnalysis riskAnalysis = new RiskAnalysis();

        // Act
        user.setId(7);
        user.setUsername("user7");
        user.setPassword("secret");
        user.setEmail("user7@example.test");
        user.setRole("user");
        user.setValidasi("terverifikasi");
        user.setProfilePicture("profile.png");
        user.setPhoneNumber("08123456789");
        user.setPersonalData(personalData);
        user.setLifestyleData(lifestyleData);
        user.setFamilyDiseaseHistoryList(familyHistory);
        user.setPersonalDiseases(personalDiseases);
        user.setQuestionnaireResults(questionnaireResults);
        user.setRecommendation("Rekomendasi Makan\n- Sayur");
        user.setRiskAnalysis(riskAnalysis);

        // Assert
        assertThat(user.getId()).isEqualTo(7);
        assertThat(user.getUsername()).isEqualTo("user7");
        assertThat(user.getPassword()).isEqualTo("secret");
        assertThat(user.getEmail()).isEqualTo("user7@example.test");
        assertThat(user.getRole()).isEqualTo("user");
        assertThat(user.getValidasi()).isEqualTo("terverifikasi");
        assertThat(user.getProfilePicture()).isEqualTo("profile.png");
        assertThat(user.getPhoneNumber()).isEqualTo("08123456789");
        assertThat(user.getPersonalData()).isSameAs(personalData);
        assertThat(user.getLifestyleData()).isSameAs(lifestyleData);
        assertThat(user.getFamilyDiseaseHistoryList()).isSameAs(familyHistory);
        assertThat(user.getPersonalDiseases()).isSameAs(personalDiseases);
        assertThat(user.getQuestionnaireResults()).isSameAs(questionnaireResults);
        assertThat(user.getRecommendation()).isEqualTo("Rekomendasi Makan\n- Sayur");
        assertThat(user.getRiskAnalysis()).isSameAs(riskAnalysis);
    }

    @Test
    void shouldInitializeValidationAndQuestionnaireResults() {
        // Arrange & Act
        User user = new User();

        // Assert
        assertThat(user.getValidasi()).isEqualTo("belum");
        assertThat(user.getQuestionnaireResults()).isEmpty();
    }

    @Test
    void shouldAppendQuestionnaireResult() {
        // Arrange
        User user = new User();
        QuestionnaireResult result = new QuestionnaireResult("Kesehatan", List.of());

        // Act
        user.addQuestionnaireResult(result);

        // Assert
        assertThat(user.getQuestionnaireResults()).containsExactly(result);
    }

    @Test
    void shouldExtractTrimmedBulletItemsFromRequestedRecommendationSection() {
        // Arrange
        User user = new User();
        user.setRecommendation("  Rekomendasi Makan  \r\n - Sayur \r\n catatan\r\n- Buah\r\n"
                + "Rekomendasi Tidur\n- Tidur cukup\nRekomendasi Aktivitas\n- Jalan kaki");

        // Act
        List<String> food = user.getFoodRecommendations();
        List<String> sleep = user.getSleepRecommendations();
        List<String> activity = user.getActivityRecommendations();

        // Assert
        assertThat(food).containsExactly("- Sayur", "- Buah");
        assertThat(sleep).containsExactly("- Tidur cukup");
        assertThat(activity).containsExactly("- Jalan kaki");
    }

    @Test
    void shouldReturnNoRecommendationsWhenTextIsNullOrEmpty() {
        // Arrange
        User user = new User();

        // Act
        List<String> nullRecommendation = user.getFoodRecommendations();
        user.setRecommendation("");
        List<String> emptyRecommendation = user.getFoodRecommendations();

        // Assert
        assertThat(nullRecommendation).isEmpty();
        assertThat(emptyRecommendation).isEmpty();
    }
}
