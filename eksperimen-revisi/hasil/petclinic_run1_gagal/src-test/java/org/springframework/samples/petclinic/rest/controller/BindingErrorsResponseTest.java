package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BindingErrorsResponseTest {

    @Test
    void shouldStartWithNoErrorsWhenIdsAreNotProvided() {
        // Arrange and Act
        BindingErrorsResponse response = new BindingErrorsResponse();

        // Assert
        assertEquals("[]", response.toJSON());
    }

    @Test
    void shouldRejectBodyIdWhenNoPathIdIsProvided() {
        // Arrange and Act
        BindingErrorsResponse response = new BindingErrorsResponse(12);

        // Assert
        String json = response.toJSON();
        assertTrue(json.contains("\"fieldName\":\"id\""));
        assertTrue(json.contains("\"fieldValue\":\"12\""));
        assertTrue(json.contains("\"errorMessage\":\"must not be specified\""));
    }

    @Test
    void shouldAllowMatchingPathAndBodyIds() {
        // Arrange and Act
        BindingErrorsResponse response = new BindingErrorsResponse(12, 12);

        // Assert
        assertEquals("[]", response.toJSON());
    }

    @Test
    void shouldRejectBodyIdThatDiffersFromPathId() {
        // Arrange and Act
        BindingErrorsResponse response = new BindingErrorsResponse(12, 13);

        // Assert
        String json = response.toJSON();
        assertTrue(json.contains("\"fieldValue\":\"13\""));
        assertTrue(json.contains("\"errorMessage\":\"does not match pathId: 12\""));
    }

    @Test
    void shouldConvertBindingResultErrorsToJsonAndText() {
        // Arrange
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "owner");
        bindingResult.addError(new FieldError("owner", "firstName", null, false, null, null, "must not be blank"));
        BindingErrorsResponse response = new BindingErrorsResponse();

        // Act
        response.addAllErrors(bindingResult);
        String json = response.toJSON();

        // Assert
        assertTrue(json.contains("\"objectName\":\"owner\""));
        assertTrue(json.contains("\"fieldName\":\"firstName\""));
        assertTrue(json.contains("\"fieldValue\":\"null\""));
        assertTrue(json.contains("\"errorMessage\":\"must not be blank\""));
        assertTrue(response.toString().contains("BindingError"));
    }
}
