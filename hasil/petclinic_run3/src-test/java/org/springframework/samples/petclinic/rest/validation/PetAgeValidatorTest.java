package org.springframework.samples.petclinic.rest.validation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.stream.Stream;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;

class PetAgeValidatorTest {

    private final PetAgeValidator validator = new PetAgeValidator();

    @Test
    void shouldAcceptNullAndValidBirthDates() {
        ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);

        assertThat(validator.isValid(null, context)).isTrue();
        assertThat(validator.isValid(LocalDate.of(2000, 1, 1), context)).isTrue();

        verifyNoInteractions(context);
    }

    @ParameterizedTest
    @MethodSource("invalidBirthDates")
    void shouldRejectInvalidBirthDatesWithSpecificViolation(LocalDate birthDate, String message) {
        ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);
        ConstraintValidatorContext.ConstraintViolationBuilder builder =
            mock(ConstraintValidatorContext.ConstraintViolationBuilder.class);
        when(context.buildConstraintViolationWithTemplate(message)).thenReturn(builder);
        when(builder.addConstraintViolation()).thenReturn(context);

        assertThat(validator.isValid(birthDate, context)).isFalse();

        verify(context).disableDefaultConstraintViolation();
        verify(context).buildConstraintViolationWithTemplate(message);
        verify(builder).addConstraintViolation();
    }

    private static Stream<Arguments> invalidBirthDates() {
        return Stream.of(
            Arguments.of(LocalDate.of(2999, 1, 1), "Birth date cannot be in the future"),
            Arguments.of(LocalDate.of(1900, 1, 1), "Birth date cannot be older than 50 years")
        );
    }
}
