package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class PersonalDiseaseTest {

    @Test
    void shouldExposeAllAssignedDiseaseFields() {
        PersonalDisease disease = new PersonalDisease();
        disease.setName("Asma");
        disease.setDiagnosedYear(2018);
        disease.setActiveStatus("Aktif");
        disease.setHospitalized(true);
        disease.setUnderTreatment(true);
        disease.setTreatmentDetails("Inhaler");

        assertThat(disease.getName()).isEqualTo("Asma");
        assertThat(disease.getDiagnosedYear()).isEqualTo(2018);
        assertThat(disease.getActiveStatus()).isEqualTo("Aktif");
        assertThat(disease.isHospitalized()).isTrue();
        assertThat(disease.isUnderTreatment()).isTrue();
        assertThat(disease.getTreatmentDetails()).isEqualTo("Inhaler");
    }

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    void shouldPreserveBooleanValues(boolean value) {
        PersonalDisease disease = new PersonalDisease();
        disease.setHospitalized(value);
        disease.setUnderTreatment(value);

        assertThat(disease.isHospitalized()).isEqualTo(value);
        assertThat(disease.isUnderTreatment()).isEqualTo(value);
    }
}
