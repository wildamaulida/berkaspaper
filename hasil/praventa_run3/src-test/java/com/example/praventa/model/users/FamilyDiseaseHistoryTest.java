package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FamilyDiseaseHistoryTest {

    @Test
    void shouldExposeAllAssignedFields() {
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        history.setRelation("Ibu");
        history.setDiseaseName("Diabetes");
        history.setDiagnosedAge(52);
        history.setStatus("Aktif");

        assertThat(history.getRelation()).isEqualTo("Ibu");
        assertThat(history.getDiseaseName()).isEqualTo("Diabetes");
        assertThat(history.getDiagnosedAge()).isEqualTo(52);
        assertThat(history.getStatus()).isEqualTo("Aktif");
    }

    @Test
    void shouldDescribeAllFieldsInToString() {
        FamilyDiseaseHistory history = new FamilyDiseaseHistory();
        history.setRelation("Ayah");
        history.setDiseaseName("Hipertensi");
        history.setDiagnosedAge(60);
        history.setStatus("Terkontrol");

        assertThat(history.toString()).isEqualTo(
                "FamilyDiseaseHistory{relation='Ayah', diseaseName='Hipertensi', diagnosedAge=60, status='Terkontrol'}");
    }
}
