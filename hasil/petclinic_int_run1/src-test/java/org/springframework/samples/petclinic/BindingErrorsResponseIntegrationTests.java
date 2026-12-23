package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.rest.controller.BindingErrorsResponse;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:binding_errors_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "petclinic.security.enable=false"
})
class BindingErrorsResponseIntegrationTests {

    @Test
    void shouldSerializeBodyIdThatMustNotBeSpecified() {
        BindingErrorsResponse response = new BindingErrorsResponse(7);

        assertThat(response.toJSON())
            .contains("\"objectName\":\"body\"")
            .contains("\"fieldName\":\"id\"")
            .contains("\"fieldValue\":\"7\"")
            .contains("\"errorMessage\":\"must not be specified\"");
        assertThat(response.toString()).contains("bindingErrors=");
    }

    @Test
    void shouldReportOnlyMismatchedPathAndBodyIds() {
        BindingErrorsResponse mismatch = new BindingErrorsResponse(4, 7);
        BindingErrorsResponse match = new BindingErrorsResponse(4, 4);

        assertThat(mismatch.toJSON()).contains("does not match pathId: 4");
        assertThat(match.toJSON()).isEqualTo("[]");
    }

    @Test
    void shouldSerializeEveryFieldErrorFromBindingResult() {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "owner");
        bindingResult.addError(new FieldError(
            "owner", "firstName", "rejected-value", false, null, null, "must not be empty"));
        BindingErrorsResponse response = new BindingErrorsResponse();

        response.addAllErrors(bindingResult);

        assertThat(response.toJSON())
            .contains("\"objectName\":\"owner\"")
            .contains("\"fieldName\":\"firstName\"")
            .contains("\"fieldValue\":\"rejected-value\"")
            .contains("\"errorMessage\":\"must not be empty\"");
        assertThat(response.toString())
            .contains("objectName=owner")
            .contains("fieldName=firstName")
            .contains("errorMessage=must not be empty");
    }
}
