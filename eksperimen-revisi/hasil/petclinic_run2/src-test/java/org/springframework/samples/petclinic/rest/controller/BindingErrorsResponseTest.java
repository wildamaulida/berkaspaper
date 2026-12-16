package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BindingErrorsResponseTest {

    @Test
    void shouldSerializeBodyIdWithoutPathIdAsInvalid() {
        // Arrange and Act
        String json = new BindingErrorsResponse(null, 7).toJSON();

        // Assert
        assertTrue(json.contains("\"objectName\":\"body\""));
        assertTrue(json.contains("\"fieldName\":\"id\""));
        assertTrue(json.contains("\"fieldValue\":\"7\""));
        assertTrue(json.contains("\"errorMessage\":\"must not be specified\""));
    }

    @Test
    void shouldSerializeMismatchedPathAndBodyIds() {
        // Arrange and Act
        String json = new BindingErrorsResponse(3, 7).toJSON();

        // Assert
        assertTrue(json.contains("\"errorMessage\":\"does not match pathId: 3\""));
        assertTrue(json.contains("\"fieldValue\":\"7\""));
    }

    @Test
    void shouldNotCreateIdErrorWhenIdsAreAbsentOrMatch() {
        // Arrange and Act
        String noIds = new BindingErrorsResponse().toJSON();
        String matchingIds = new BindingErrorsResponse(7, 7).toJSON();

        // Assert
        assertTrue(noIds.equals("[]"));
        assertTrue(matchingIds.equals("[]"));
    }

    @Test
    void shouldSerializeFieldErrorsFromBindingResult() {
        // Arrange
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "pet");
        bindingResult.addError(new FieldError("pet", "name", null, false, null, null, "must not be blank"));
        BindingErrorsResponse response = new BindingErrorsResponse();

        // Act
        response.addAllErrors(bindingResult);
        String json = response.toJSON();

        // Assert
        assertTrue(json.contains("\"objectName\":\"pet\""));
        assertTrue(json.contains("\"fieldName\":\"name\""));
        assertTrue(json.contains("\"fieldValue\":\"null\""));
        assertTrue(json.contains("\"errorMessage\":\"must not be blank\""));
    }

    @Test
    void shouldRenderBindingErrorsInDiagnosticString() {
        BindingErrorsResponse response = new BindingErrorsResponse(null, 7);

        assertEquals(
            "BindingErrorsResponse [bindingErrors=[BindingError [objectName=body, fieldName=id, fieldValue=7, " +
                "errorMessage=must not be specified]]]",
            response.toString());
    }
}
