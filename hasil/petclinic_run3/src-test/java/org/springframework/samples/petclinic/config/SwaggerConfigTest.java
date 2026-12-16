package org.springframework.samples.petclinic.config;

import static org.assertj.core.api.Assertions.assertThat;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

class SwaggerConfigTest {

    @Test
    void shouldConfigureApiDocumentationMetadata() {
        OpenAPI openAPI = new SwaggerConfig().customOpenAPI();

        assertThat(openAPI.getComponents()).isNotNull();
        assertThat(openAPI.getInfo().getTitle()).isEqualTo("REST Petclinic backend API documentation");
        assertThat(openAPI.getInfo().getVersion()).isEqualTo("1.0");
        assertThat(openAPI.getInfo().getTermsOfService())
            .isEqualTo("https://github.com/spring-petclinic/spring-petclinic-rest/blob/master/terms.txt");
        assertThat(openAPI.getInfo().getLicense().getName()).isEqualTo("Apache 2.0");
        assertThat(openAPI.getInfo().getLicense().getUrl()).isEqualTo("http://www.apache.org/licenses/LICENSE-2.0");
        assertThat(openAPI.getInfo().getLicense().getExtensions()).isEmpty();
        assertThat(openAPI.getInfo().getContact().getName()).isEqualTo("Vitaliy Fedoriv");
        assertThat(openAPI.getInfo().getContact().getEmail()).isEqualTo("vitaliy.fedoriv@gmail.com");
        assertThat(openAPI.getInfo().getContact().getUrl())
            .isEqualTo("https://github.com/spring-petclinic/spring-petclinic-rest");
    }
}
