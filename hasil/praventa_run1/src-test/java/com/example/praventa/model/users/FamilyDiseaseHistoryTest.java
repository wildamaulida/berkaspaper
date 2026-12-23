package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FamilyDiseaseHistoryTest {

    @Test
    void shouldRoundTripAllHistoryFields() {
        // Arrange
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();

        // Act
        history.setRelation("Ibu");
        history.setDiseaseName("Hipertensi");
        history.setDiagnosedAge(52);
        history.setStatus("Aktif");

        // Assert
        assertThat(history.getRelation()).isEqualTo("Ibu");
        assertThat(history.getDiseaseName()).isEqualTo("Hipertensi");
        assertThat(history.getDiagnosedAge()).isEqualTo(52);
        assertThat(history.getStatus()).isEqualTo("Aktif");
    }

    @Test
    void shouldDescribeAllFieldsInToString() {
        // Arrange
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        history.setRelation("Ayah");
        history.setDiseaseName("Diabetes");
        history.setDiagnosedAge(48);
        history.setStatus("Selesai");

        // Act
        String description = history.toString();

        // Assert
        assertThat(description).isEqualTo(
                "FamilyDiseaseHistory{relation='Ayah', diseaseName='Diabetes', diagnosedAge=48, status='Selesai'}");
    }
}
