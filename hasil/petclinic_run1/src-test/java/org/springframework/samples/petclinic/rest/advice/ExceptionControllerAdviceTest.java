package org.springframework.samples.petclinic.rest.advice;

import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.samples.petclinic.rest.dto.ValidationMessageDto;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.core.MethodParameter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExceptionControllerAdviceTest {

    private ExceptionControllerAdvice advice;
    private MockHttpServletRequest request;

    @BeforeEach
    void setUp() {
        advice = new ExceptionControllerAdvice();
        request = new MockHttpServletRequest("POST", "/api/owners");
        request.setServerName("localhost");
        request.setServerPort(8080);
    }

    @Test
    void shouldReturnInternalServerErrorProblemForUnexpectedException() {
        // Arrange
        IllegalStateException exception = new IllegalStateException("failure");

        // Act
        var response = advice.handleGeneralException(exception, request);

        // Assert
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertProblem(response.getBody(), HttpStatus.INTERNAL_SERVER_ERROR, IllegalStateException.class.getSimpleName(),
            "An unexpected error occurred while processing your request");
    }

    @Test
    void shouldReturnNotFoundProblemForDataIntegrityViolation() {
        // Arrange
        DataIntegrityViolationException exception = new DataIntegrityViolationException("constraint");

        // Act
        var response = advice.handleDataIntegrityViolationException(exception, request);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertProblem(response.getBody(), HttpStatus.NOT_FOUND, DataIntegrityViolationException.class.getSimpleName(),
            "The requested resource could not be processed due to a data constraint violation");
    }

    @Test
    void shouldReturnBadRequestWithValidationDetailsForBindingErrors() throws Exception {
        // Arrange
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "owner");
        bindingResult.addError(new FieldError("owner", "firstName", "", false, null, null, "must not be blank"));
        bindingResult.addError(new FieldError("owner", "lastName", null, false, null, null, null));
        MethodParameter parameter = new MethodParameter(
            ExceptionControllerAdviceTest.class.getDeclaredMethod("controllerMethod", Object.class), 0);
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(parameter, bindingResult);

        // Act
        var response = advice.handleMethodArgumentNotValidException(exception, request);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        ProblemDetail problem = response.getBody();
        assertProblem(problem, HttpStatus.BAD_REQUEST, MethodArgumentNotValidException.class.getSimpleName(),
            "The request contains invalid or missing parameters");
        List<?> validationErrors = (List<?>) problem.getProperties().get("schemaValidationErrors");
        assertEquals(2, validationErrors.size());
        ValidationMessageDto validationError = (ValidationMessageDto) validationErrors.get(0);
        assertEquals("Field 'firstName' must not be blank (rejected value: )", validationError.getMessage());
        assertEquals("firstName", validationError.getAdditionalProperty("field"));
        assertEquals("", validationError.getAdditionalProperty("rejectedValue"));
        assertEquals("must not be blank", validationError.getAdditionalProperty("defaultMessage"));
        ValidationMessageDto nullValueError = (ValidationMessageDto) validationErrors.get(1);
        assertEquals("Field 'lastName' Validation failed (rejected value: null)", nullValueError.getMessage());
        assertEquals("null", nullValueError.getAdditionalProperty("rejectedValue"));
        assertEquals("Validation failed", nullValueError.getAdditionalProperty("defaultMessage"));
    }

    @Test
    void shouldReturnEmptyValidationDetailsWhenBindingResultHasNoErrors() throws Exception {
        // Arrange
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "owner");
        MethodParameter parameter = new MethodParameter(
            ExceptionControllerAdviceTest.class.getDeclaredMethod("controllerMethod", Object.class), 0);
        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(parameter, bindingResult);

        // Act
        var response = advice.handleMethodArgumentNotValidException(exception, request);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(List.of(), response.getBody().getProperties().get("schemaValidationErrors"));
    }

    private void assertProblem(ProblemDetail problem, HttpStatus status, String title, String detail) {
        assertEquals(status.value(), problem.getStatus());
        assertEquals(title, problem.getTitle());
        assertEquals(detail, problem.getDetail());
        assertEquals(request.getRequestURL().toString(), problem.getType().toString());
        assertInstanceOf(Instant.class, problem.getProperties().get("timestamp"));
        assertTrue(problem.getProperties().containsKey("schemaValidationErrors"));
    }

    private void controllerMethod(Object requestBody) {
    }
}
