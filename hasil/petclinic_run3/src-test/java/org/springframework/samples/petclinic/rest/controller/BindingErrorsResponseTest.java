package org.springframework.samples.petclinic.rest.controller;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;

class BindingErrorsResponseTest {

    @Test
    void shouldSerializeValidationErrorsWithFieldAndRejectedValue() {
        BeanPropertyBindingResult bindingResult =
            new BeanPropertyBindingResult(new BindingTarget(), "owner");
        bindingResult.rejectValue("lastName", "NotBlank", new Object[0], "must not be blank");
        BindingErrorsResponse response = new BindingErrorsResponse();

        response.addAllErrors(bindingResult);

        assertThat(response.toJSON())
            .contains("\"objectName\":\"owner\"")
            .contains("\"fieldName\":\"lastName\"")
            .contains("\"fieldValue\":\"Brown\"")
            .contains("\"errorMessage\":\"must not be blank\"");
        assertThat(response.toString())
            .contains("BindingErrorsResponse [bindingErrors=")
            .contains("BindingError [objectName=owner, fieldName=lastName, fieldValue=Brown, "
                + "errorMessage=must not be blank]");
    }

    @Test
    void shouldReportOnlyBodyIdsAndMismatchedPathIds() {
        assertThat(new BindingErrorsResponse().toJSON()).isEqualTo("[]");
        assertThat(new BindingErrorsResponse(12).toJSON())
            .contains("\"objectName\":\"body\"")
            .contains("\"fieldName\":\"id\"")
            .contains("\"fieldValue\":\"12\"")
            .contains("\"errorMessage\":\"must not be specified\"");
        assertThat(new BindingErrorsResponse(3, 9).toJSON())
            .contains("\"fieldValue\":\"9\"")
            .contains("\"errorMessage\":\"does not match pathId: 3\"");
        assertThat(new BindingErrorsResponse(3, 3).toJSON()).isEqualTo("[]");
    }

    static class BindingTarget {
        public String getLastName() {
            return "Brown";
        }
    }
}
