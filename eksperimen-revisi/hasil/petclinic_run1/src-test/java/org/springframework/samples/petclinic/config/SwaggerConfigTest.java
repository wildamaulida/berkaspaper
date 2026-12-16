package org.springframework.samples.petclinic.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SwaggerConfigTest {

    @Test
    void shouldBuildApiDocumentationWithContactAndLicense() {
        // Arrange
        SwaggerConfig configuration = new SwaggerConfig();

        // Act
        OpenAPI openAPI = configuration.customOpenAPI();

        // Assert
        assertNotNull(openAPI);
        assertNotNull(openAPI.getComponents());
        assertEquals("REST Petclinic backend API documentation", openAPI.getInfo().getTitle());
        assertEquals("1.0", openAPI.getInfo().getVersion());
        assertEquals("https://github.com/spring-petclinic/spring-petclinic-rest/blob/master/terms.txt",
            openAPI.getInfo().getTermsOfService());
        assertEquals("Vitaliy Fedoriv", openAPI.getInfo().getContact().getName());
        assertEquals("vitaliy.fedoriv@gmail.com", openAPI.getInfo().getContact().getEmail());
        assertEquals("https://github.com/spring-petclinic/spring-petclinic-rest",
            openAPI.getInfo().getContact().getUrl());
        assertEquals("Apache 2.0", openAPI.getInfo().getLicense().getName());
        assertEquals("http://www.apache.org/licenses/LICENSE-2.0", openAPI.getInfo().getLicense().getUrl());
    }
}
