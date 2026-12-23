package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonalDiseaseTest {

    @Test
    void shouldStoreDiseaseDetailsAndBooleanStates() {
        // Arrange
        PersonalDisease disease = new PersonalDisease();

        // Act
        disease.setName("hypertension");
        disease.setDiagnosedYear(2020);
        disease.setActiveStatus("active");
        disease.setHospitalized(true);
        disease.setUnderTreatment(false);
        disease.setTreatmentDetails("daily medication");

        // Assert
        assertAll(
                () -> assertEquals("hypertension", disease.getName()),
                () -> assertEquals(2020, disease.getDiagnosedYear()),
                () -> assertEquals("active", disease.getActiveStatus()),
                () -> assertEquals(true, disease.isHospitalized()),
                () -> assertEquals(false, disease.isUnderTreatment()),
                () -> assertEquals("daily medication", disease.getTreatmentDetails())
        );

        disease.setHospitalized(false);
        disease.setUnderTreatment(true);

        assertAll(
                () -> assertEquals(false, disease.isHospitalized()),
                () -> assertEquals(true, disease.isUnderTreatment())
        );
    }
}
