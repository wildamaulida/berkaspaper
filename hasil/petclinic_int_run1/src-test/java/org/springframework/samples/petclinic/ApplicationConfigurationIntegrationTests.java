package org.springframework.samples.petclinic;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:application_config_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "petclinic.security.enable=false"
})
class ApplicationConfigurationIntegrationTests {

    @Autowired
    private OpenAPI openAPI;

    @Test
    void shouldExposeConfiguredOpenApiMetadata() {
        assertThat(openAPI.getInfo().getTitle()).isEqualTo("REST Petclinic backend API documentation");
        assertThat(openAPI.getInfo().getVersion()).isEqualTo("1.0");
        assertThat(openAPI.getInfo().getContact().getName()).isEqualTo("Vitaliy Fedoriv");
        assertThat(openAPI.getInfo().getLicense().getName()).isEqualTo("Apache 2.0");
        assertThat(openAPI.getComponents()).isNotNull();
    }
}
