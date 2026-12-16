package org.springframework.samples.petclinic.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SwaggerConfigTest {

    @Test
    void shouldCreateOpenApiBeanWithPetclinicMetadata() {
        // Arrange
        try (AnnotationConfigApplicationContext context =
                 new AnnotationConfigApplicationContext(SwaggerConfig.class)) {

            // Act
            OpenAPI openAPI = context.getBean(OpenAPI.class);

            // Assert
            assertEquals("REST Petclinic backend API documentation", openAPI.getInfo().getTitle());
            assertEquals("1.0", openAPI.getInfo().getVersion());
            assertEquals(
                "https://github.com/spring-petclinic/spring-petclinic-rest/blob/master/terms.txt",
                openAPI.getInfo().getTermsOfService());
            assertEquals(
                "This is the REST API documentation of the Spring Petclinic backend. " +
                    "If authentication is enabled, use admin/admin when calling the APIs",
                openAPI.getInfo().getDescription());
            assertEquals("Apache 2.0", openAPI.getInfo().getLicense().getName());
            assertEquals("http://www.apache.org/licenses/LICENSE-2.0", openAPI.getInfo().getLicense().getUrl());
            assertEquals("Vitaliy Fedoriv", openAPI.getInfo().getContact().getName());
            assertEquals("vitaliy.fedoriv@gmail.com", openAPI.getInfo().getContact().getEmail());
            assertEquals("https://github.com/spring-petclinic/spring-petclinic-rest",
                openAPI.getInfo().getContact().getUrl());
        }
    }
}
