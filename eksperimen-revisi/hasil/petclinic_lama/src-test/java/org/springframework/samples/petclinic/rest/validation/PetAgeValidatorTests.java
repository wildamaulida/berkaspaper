package org.springframework.samples.petclinic.rest.validation;

import java.time.LocalDate;

import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PetAgeValidatorTests {

    private final PetAgeValidator validator = new PetAgeValidator();

    @Test
    void acceptsNullAndTodayAndFiftyYearsAgo() {
        ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);

        assertThat(validator.isValid(null, context)).isTrue();
        assertThat(validator.isValid(LocalDate.now(), context)).isTrue();
        assertThat(validator.isValid(LocalDate.now().minusYears(50), context)).isTrue();
    }

    @Test
    void rejectsFutureDateWithSpecificMessage() {
        ConstraintValidatorContext context = violationContext("Birth date cannot be in the future");

        assertThat(validator.isValid(LocalDate.now().plusDays(1), context)).isFalse();
    }

    @Test
    void rejectsDateOlderThanFiftyYearsWithSpecificMessage() {
        ConstraintValidatorContext context = violationContext("Birth date cannot be older than 50 years");

        assertThat(validator.isValid(LocalDate.now().minusYears(50).minusDays(1), context)).isFalse();
    }

    private static ConstraintValidatorContext violationContext(String message) {
        ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);
        ConstraintValidatorContext.ConstraintViolationBuilder builder =
            mock(ConstraintValidatorContext.ConstraintViolationBuilder.class);
        when(context.buildConstraintViolationWithTemplate(message)).thenReturn(builder);
        when(builder.addConstraintViolation()).thenReturn(context);
        return context;
    }
}
