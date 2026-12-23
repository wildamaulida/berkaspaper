package com.example.praventa.model.users;

import com.example.praventa.model.questionnaire.QuestionnaireResult;
import com.example.praventa.model.questionnaire.RiskAnalysis;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class UserTest {

    @Test
    void shouldInitializeDefaultsAndConstructorFields() {
        // Arrange & Act
        User user = new User(7, "nara", "nara@example.test", "user", "profile.png", "0812");

        // Assert
        assertAll(
                () -> assertEquals(7, user.getId()),
                () -> assertEquals("nara", user.getUsername()),
                () -> assertEquals("nara@example.test", user.getEmail()),
                () -> assertEquals("user", user.getRole()),
                () -> assertEquals("profile.png", user.getProfilePicture()),
                () -> assertEquals("0812", user.getPhoneNumber()),
                () -> assertEquals("belum", user.getValidasi()),
                () -> assertEquals(List.of(), user.getQuestionnaireResults())
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE})
    void shouldStoreIdAtIntegerBoundaries(int id) {
        // Arrange
        User user = new User();

        // Act
        user.setId(id);

        // Assert
        assertEquals(id, user.getId());
    }

    @Test
    void shouldStoreAllProfileAndDomainFields() {
        // Arrange
        User user = new User();
        PersonalData personalData = new PersonalData();
        LifestyleData lifestyleData = new LifestyleData();
        List<FamilyDiseaseHistory> familyHistory = List.of(new FamilyDiseaseHistory());
        List<PersonalDisease> diseases = List.of(new PersonalDisease());
        List<QuestionnaireResult> results = List.of(new QuestionnaireResult());
        RiskAnalysis analysis = new RiskAnalysis();

        // Act
        user.setUsername("nara");
        user.setPassword("secret");
        user.setEmail("nara@example.test");
        user.setRole("user");
        user.setProfilePicture("profile.png");
        user.setPhoneNumber("0812");
        user.setValidasi("valid");
        user.setPersonalData(personalData);
        user.setLifestyleData(lifestyleData);
        user.setFamilyDiseaseHistoryList(familyHistory);
        user.setPersonalDiseases(diseases);
        user.setQuestionnaireResults(results);
        user.setRecommendation("rekomendasi");
        user.setRiskAnalysis(analysis);

        // Assert
        assertAll(
                () -> assertEquals("nara", user.getUsername()),
                () -> assertEquals("secret", user.getPassword()),
                () -> assertEquals("nara@example.test", user.getEmail()),
                () -> assertEquals("user", user.getRole()),
                () -> assertEquals("profile.png", user.getProfilePicture()),
                () -> assertEquals("0812", user.getPhoneNumber()),
                () -> assertEquals("valid", user.getValidasi()),
                () -> assertSame(personalData, user.getPersonalData()),
                () -> assertSame(lifestyleData, user.getLifestyleData()),
                () -> assertSame(familyHistory, user.getFamilyDiseaseHistoryList()),
                () -> assertSame(diseases, user.getPersonalDiseases()),
                () -> assertSame(results, user.getQuestionnaireResults()),
                () -> assertEquals("rekomendasi", user.getRecommendation()),
                () -> assertSame(analysis, user.getRiskAnalysis())
        );
    }

    @Test
    void shouldAppendQuestionnaireResult() {
        // Arrange
        User user = new User();
        QuestionnaireResult result = new QuestionnaireResult("sleep", List.of());

        // Act
        user.addQuestionnaireResult(result);

        // Assert
        assertEquals(List.of(result), user.getQuestionnaireResults());
    }

    @Test
    void shouldReturnNoRecommendationsWhenTextIsNullOrEmpty() {
        // Arrange
        User user = new User();

        // Assert
        assertAll(
                () -> assertEquals(List.of(), user.getFoodRecommendations()),
                () -> assertEquals(List.of(), user.getSleepRecommendations()),
                () -> assertEquals(List.of(), user.getActivityRecommendations())
        );

        // Act
        user.setRecommendation("");

        // Assert
        assertAll(
                () -> assertEquals(List.of(), user.getFoodRecommendations()),
                () -> assertEquals(List.of(), user.getSleepRecommendations()),
                () -> assertEquals(List.of(), user.getActivityRecommendations())
        );
    }

    @Test
    void shouldExtractBulletLinesOnlyFromMatchingRecommendationSections() {
        // Arrange
        User user = new User();
        user.setRecommendation("Header\n"
                + "Rekomendasi Makan:\n"
                + "  - Sayur\n"
                + "catatan yang bukan poin\n"
                + "- Buah\n"
                + "Rekomendasi Tidur:\n"
                + "- Tidur cukup\n"
                + "Rekomendasi Aktivitas:\n"
                + "- Jalan kaki");

        // Act & Assert
        assertAll(
                () -> assertEquals(List.of("- Sayur", "- Buah"), user.getFoodRecommendations()),
                () -> assertEquals(List.of("- Tidur cukup"), user.getSleepRecommendations()),
                () -> assertEquals(List.of("- Jalan kaki"), user.getActivityRecommendations())
        );
    }
}
