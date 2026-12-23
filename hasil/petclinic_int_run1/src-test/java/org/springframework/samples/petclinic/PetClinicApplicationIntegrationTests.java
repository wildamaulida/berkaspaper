package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;

class PetClinicApplicationIntegrationTests {

    @Test
    void shouldStartApplicationThroughItsMainEntryPoint() {
        assertThatCode(() -> PetClinicApplication.main(new String[] {
            "--spring.profiles.active=h2,spring-data-jpa",
            "--spring.datasource.url=jdbc:h2:mem:application_main_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
            "--server.port=0",
            "--petclinic.security.enable=false"
        })).doesNotThrowAnyException();
    }
}
