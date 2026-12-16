package org.springframework.samples.petclinic.rest.advice;

import java.lang.reflect.Method;

import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.core.MethodParameter;

import static org.assertj.core.api.Assertions.assertThat;

class ExceptionControllerAdviceTests {

    private final ExceptionControllerAdvice advice = new ExceptionControllerAdvice();

    @Test
    void generalExceptionProducesInternalServerErrorProblemDetail() {
        var response = advice.handleGeneralException(new IllegalArgumentException("bad"), request());

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).extracting(ProblemDetail::getTitle)
            .isEqualTo("IllegalArgumentException");
        assertThat(response.getBody().getDetail()).contains("unexpected");
    }

    @Test
    void dataIntegrityExceptionProducesNotFoundProblemDetail() {
        var response = advice.handleDataIntegrityViolationException(
            new DataIntegrityViolationException("duplicate"), request());

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody().getDetail()).contains("constraint violation");
    }

    @Test
    void invalidRequestWithoutErrorsStillProducesBadRequest() throws Exception {
        var binding = new BeanPropertyBindingResult(new Object(), "request");
        var exception = new MethodArgumentNotValidException(parameter(), binding);

        var response = advice.handleMethodArgumentNotValidException(exception, request());

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().getProperties()).containsKey("schemaValidationErrors");
    }

    @Test
    void invalidRequestIncludesConcreteFieldErrorDetails() throws Exception {
        var binding = new BeanPropertyBindingResult(new Object(), "request");
        binding.addError(new FieldError("request", "name", null, false, null, null, "must be present"));
        var exception = new MethodArgumentNotValidException(parameter(), binding);

        var response = advice.handleMethodArgumentNotValidException(exception, request());
        var errors = response.getBody().getProperties().get("schemaValidationErrors");

        assertThat(errors).asList().hasSize(1);
        assertThat(errors.toString()).contains("name", "must be present", "null");
    }

    private static MockHttpServletRequest request() {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/test");
        request.setRequestURI("/api/test");
        return request;
    }

    private static MethodParameter parameter() throws NoSuchMethodException {
        Method method = ExceptionControllerAdviceTests.class.getDeclaredMethod("dummy", String.class);
        return new MethodParameter(method, 0);
    }

    @SuppressWarnings("unused")
    private static void dummy(String value) {
    }
}
