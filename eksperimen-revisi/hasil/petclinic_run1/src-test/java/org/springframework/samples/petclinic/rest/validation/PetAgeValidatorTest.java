package org.springframework.samples.petclinic.rest.validation;

import java.time.LocalDate;
import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PetAgeValidatorTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        validatorFactory.close();
    }

    @Test
    void shouldAcceptNullBirthDate() {
        // Arrange
        PetRecord pet = new PetRecord(null);

        // Act
        Set<ConstraintViolation<PetRecord>> violations = validator.validate(pet);

        // Assert
        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldAcceptBirthDateYoungerThanFiftyYears() {
        // Arrange
        PetRecord pet = new PetRecord(LocalDate.now().minusYears(49));

        // Act
        Set<?> violations = validator.validate(pet);

        // Assert
        assertTrue(violations.isEmpty());
    }

    @Test
    void shouldRejectBirthDateInTheFutureWithSpecificMessage() {
        // Arrange
        PetRecord pet = new PetRecord(LocalDate.of(9999, 1, 1));

        // Act
        Set<ConstraintViolation<PetRecord>> violations = validator.validate(pet);

        // Assert
        assertEquals(1, violations.size());
        assertEquals("Birth date cannot be in the future", violations.iterator().next().getMessage());
    }

    @Test
    void shouldRejectBirthDateOlderThanFiftyYearsWithSpecificMessage() {
        // Arrange
        PetRecord pet = new PetRecord(LocalDate.of(1, 1, 1));

        // Act
        Set<ConstraintViolation<PetRecord>> violations = validator.validate(pet);

        // Assert
        assertEquals(1, violations.size());
        assertEquals("Birth date cannot be older than 50 years", violations.iterator().next().getMessage());
    }

    private static class PetRecord {

        @PetAgeValidation
        private final LocalDate birthDate;

        private PetRecord(LocalDate birthDate) {
            this.birthDate = birthDate;
        }
    }
}
