package org.springframework.samples.petclinic.rest.advice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.core.MethodParameter;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class ExceptionControllerAdviceTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new ExceptionTriggerController())
            .setControllerAdvice(new ExceptionControllerAdvice())
            .build();
    }

    @Test
    void shouldReturnProblemDetailForUnexpectedServerErrors() throws Exception {
        mockMvc.perform(get("/advice/unexpected"))
            .andExpect(status().isInternalServerError())
            .andExpect(jsonPath("$.title").value("IllegalStateException"))
            .andExpect(jsonPath("$.detail").value(
                "An unexpected error occurred while processing your request"))
            .andExpect(jsonPath("$.type").value("http://localhost/advice/unexpected"))
            .andExpect(jsonPath("$.timestamp").exists())
            .andExpect(jsonPath("$.schemaValidationErrors").isArray());
    }

    @Test
    void shouldMapDataIntegrityFailuresToNotFoundProblemDetail() throws Exception {
        mockMvc.perform(get("/advice/integrity"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.title").value("DataIntegrityViolationException"))
            .andExpect(jsonPath("$.detail").value(
                "The requested resource could not be processed due to a data constraint violation"))
            .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void shouldIncludeRejectedFieldDetailsForInvalidRequestBodies() throws Exception {
        mockMvc.perform(post("/advice/validation").contentType("application/json")
                .content("{\"name\":\"\"}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.title").value("MethodArgumentNotValidException"))
            .andExpect(jsonPath("$.detail").value(
                "The request contains invalid or missing parameters"))
            .andExpect(jsonPath("$.schemaValidationErrors[0].field").value("name"))
            .andExpect(jsonPath("$.schemaValidationErrors[0].rejectedValue").value(""))
            .andExpect(jsonPath("$.schemaValidationErrors[0].defaultMessage").value("must not be blank"))
            .andExpect(jsonPath("$.schemaValidationErrors[0].message").value(
                "Field 'name' must not be blank (rejected value: )"));
    }

    @Test
    void shouldReturnAnEmptyValidationErrorListWhenTheBindingResultHasNoErrors() throws Exception {
        mockMvc.perform(post("/advice/validation-empty"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.title").value("MethodArgumentNotValidException"))
            .andExpect(jsonPath("$.detail").value(
                "The request contains invalid or missing parameters"))
            .andExpect(jsonPath("$.schemaValidationErrors").isArray())
            .andExpect(jsonPath("$.schemaValidationErrors").isEmpty());
    }

    @RestController
    static class ExceptionTriggerController {

        @GetMapping("/advice/unexpected")
        String unexpected() {
            throw new IllegalStateException("internal detail is not exposed");
        }

        @GetMapping("/advice/integrity")
        String integrity() {
            throw new DataIntegrityViolationException("constraint failure");
        }

        @PostMapping("/advice/validation")
        String validate(@Valid @RequestBody ValidationInput input) {
            return input.getName();
        }

        @PostMapping("/advice/validation-empty")
        String validationWithNoBindingErrors() throws Exception {
            MethodParameter parameter = new MethodParameter(
                ExceptionTriggerController.class.getDeclaredMethod("validate", ValidationInput.class), 0);
            BindingResult bindingResult =
                new BeanPropertyBindingResult(new ValidationInput(), "validationInput");
            throw new MethodArgumentNotValidException(parameter, bindingResult);
        }
    }

    static class ValidationInput {

        @NotBlank
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
