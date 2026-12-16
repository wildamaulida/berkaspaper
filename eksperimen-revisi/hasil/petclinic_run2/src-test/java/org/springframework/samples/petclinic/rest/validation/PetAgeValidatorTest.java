package org.springframework.samples.petclinic.rest.validation;

import java.time.LocalDate;

import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PetAgeValidatorTest {

    private PetAgeValidator validator;
    private ConstraintValidatorContext context;
    private ConstraintValidatorContext.ConstraintViolationBuilder violationBuilder;

    @BeforeEach
    void setUp() {
        this.validator = new PetAgeValidator();
        this.context = mock(ConstraintValidatorContext.class);
        this.violationBuilder = mock(ConstraintValidatorContext.ConstraintViolationBuilder.class);
        when(this.context.buildConstraintViolationWithTemplate(org.mockito.ArgumentMatchers.anyString()))
            .thenReturn(this.violationBuilder);
        when(this.violationBuilder.addConstraintViolation()).thenReturn(this.context);
    }

    @Test
    void shouldAcceptNullBirthDate() {
        // Act
        boolean valid = this.validator.isValid(null, this.context);

        // Assert
        assertTrue(valid);
    }

    @Test
    void shouldAcceptBirthDateWithinAllowedRange() {
        // Act
        boolean valid = this.validator.isValid(LocalDate.now().minusYears(1), this.context);

        // Assert
        assertTrue(valid);
    }

    @Test
    void shouldRejectFutureBirthDateWithSpecificViolation() {
        // Act
        boolean valid = this.validator.isValid(LocalDate.now().plusDays(1), this.context);

        // Assert
        assertFalse(valid);
        verify(this.context).disableDefaultConstraintViolation();
        verify(this.context).buildConstraintViolationWithTemplate("Birth date cannot be in the future");
        verify(this.violationBuilder).addConstraintViolation();
    }

    @Test
    void shouldRejectBirthDateOlderThanFiftyYearsWithSpecificViolation() {
        // Act
        boolean valid = this.validator.isValid(LocalDate.now().minusYears(51), this.context);

        // Assert
        assertFalse(valid);
        verify(this.context).disableDefaultConstraintViolation();
        verify(this.context).buildConstraintViolationWithTemplate("Birth date cannot be older than 50 years");
        verify(this.violationBuilder).addConstraintViolation();
    }
}
