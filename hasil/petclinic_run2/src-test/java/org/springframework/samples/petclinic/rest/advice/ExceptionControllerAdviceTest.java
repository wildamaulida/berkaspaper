package org.springframework.samples.petclinic.rest.advice;

import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.samples.petclinic.rest.dto.ValidationMessageDto;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExceptionControllerAdviceTest {

    private final ExceptionControllerAdvice advice = new ExceptionControllerAdvice();

    @Test
    void shouldBuildInternalServerProblemForUnexpectedException() {
        // Arrange
        HttpServletRequest request = request("/api/owners");
        IllegalStateException exception = new IllegalStateException("failure");

        // Act
        var response = this.advice.handleGeneralException(exception, request);

        // Assert
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        ProblemDetail problem = response.getBody();
        assertEquals("IllegalStateException", problem.getTitle());
        assertEquals("An unexpected error occurred while processing your request", problem.getDetail());
        assertEquals("http://localhost/api/owners", problem.getType().toString());
        assertTrue(problem.getProperties().get("timestamp") instanceof java.time.Instant);
        assertEquals(List.of(), problem.getProperties().get("schemaValidationErrors"));
    }

    @Test
    void shouldMapDataIntegrityViolationToNotFoundProblem() {
        // Arrange
        DataIntegrityViolationException exception = new DataIntegrityViolationException("constraint");

        // Act
        var response = this.advice.handleDataIntegrityViolationException(exception, request("/api/pets/9"));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("DataIntegrityViolationException", response.getBody().getTitle());
        assertEquals("The requested resource could not be processed due to a data constraint violation",
            response.getBody().getDetail());
        assertEquals("http://localhost/api/pets/9", response.getBody().getType().toString());
    }

    @Test
    void shouldReturnValidationProblemWithSchemaFieldDetails() {
        // Arrange
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "pet");
        bindingResult.addError(new FieldError("pet", "name", " ", false, null, null, "must not be blank"));
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        // Act
        var response = this.advice.handleMethodArgumentNotValidException(exception, request("/api/pets"));

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("The request contains invalid or missing parameters", response.getBody().getDetail());
        List<?> errors = (List<?>) response.getBody().getProperties().get("schemaValidationErrors");
        assertEquals(1, errors.size());
        ValidationMessageDto validationMessage = assertInstanceOf(ValidationMessageDto.class, errors.get(0));
        assertTrue(validationMessage.getMessage().contains("Field 'name' must not be blank (rejected value:  )"));
        assertEquals("name", validationMessage.getAdditionalProperties().get("field"));
        assertEquals(" ", validationMessage.getAdditionalProperties().get("rejectedValue"));
        assertEquals("must not be blank", validationMessage.getAdditionalProperties().get("defaultMessage"));
    }

    @Test
    void shouldReturnEmptyValidationListWhenBindingHasNoErrors() {
        // Arrange
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "pet");
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        // Act
        var response = this.advice.handleMethodArgumentNotValidException(exception, request("/api/pets"));

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(List.of(), response.getBody().getProperties().get("schemaValidationErrors"));
    }

    private HttpServletRequest request(String path) {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", path);
        request.setServerName("localhost");
        return request;
    }
}
