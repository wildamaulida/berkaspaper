package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PersonalDiseaseTest {

    @Test
    void shouldRoundTripDiseaseDetailsAndBooleanFlags() {
        // Arrange
        PersonalDisease disease = new PersonalDisease();

        // Act
        disease.setName("Asma");
        disease.setDiagnosedYear(2018);
        disease.setActiveStatus("Aktif");
        disease.setHospitalized(true);
        disease.setUnderTreatment(false);
        disease.setTreatmentDetails("Inhaler");

        // Assert
        assertThat(disease.getName()).isEqualTo("Asma");
        assertThat(disease.getDiagnosedYear()).isEqualTo(2018);
        assertThat(disease.getActiveStatus()).isEqualTo("Aktif");
        assertThat(disease.isHospitalized()).isTrue();
        assertThat(disease.isUnderTreatment()).isFalse();
        assertThat(disease.getTreatmentDetails()).isEqualTo("Inhaler");
    }

    @Test
    void shouldPreserveFalseHospitalizationAndTrueTreatmentValues() {
        // Arrange
        PersonalDisease disease = new PersonalDisease();

        // Act
        disease.setHospitalized(false);
        disease.setUnderTreatment(true);

        // Assert
        assertThat(disease.isHospitalized()).isFalse();
        assertThat(disease.isUnderTreatment()).isTrue();
    }
}
