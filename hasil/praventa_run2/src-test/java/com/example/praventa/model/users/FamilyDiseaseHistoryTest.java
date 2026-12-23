package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FamilyDiseaseHistoryTest {

    @Test
    void shouldStoreHistoryFieldsAndFormatThemInToString() {
        // Arrange
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();

        // Act
        history.setRelation("mother");
        history.setDiseaseName("diabetes");
        history.setDiagnosedAge(52);
        history.setStatus("active");

        // Assert
        assertAll(
                () -> assertEquals("mother", history.getRelation()),
                () -> assertEquals("diabetes", history.getDiseaseName()),
                () -> assertEquals(52, history.getDiagnosedAge()),
                () -> assertEquals("active", history.getStatus()),
                () -> assertEquals(
                        "FamilyDiseaseHistory{relation='mother', diseaseName='diabetes', diagnosedAge=52, status='active'}",
                        history.toString())
        );
    }
}
