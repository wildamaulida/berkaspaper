package org.springframework.samples.petclinic.rest.validation;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic-validation;DB_CLOSE_DELAY=-1")
@ActiveProfiles({"h2", "jdbc"})
class PetAgeValidationIntegrationTest {

    @Autowired
    private Validator validator;

    @Test
    void shouldAcceptNullTodayAndTheExactFiftyYearBoundary() {
        Set<ConstraintViolation<PetFieldsDto>> missingDateViolations =
            validator.validateValue(PetFieldsDto.class, "birthDate", null);
        assertTrue(missingDateViolations.stream()
            .noneMatch(violation -> violation.getConstraintDescriptor().getAnnotation() instanceof PetAgeValidation));
        assertTrue(validator.validateValue(PetFieldsDto.class, "birthDate", LocalDate.now()).isEmpty());
        assertTrue(validator.validateValue(PetFieldsDto.class, "birthDate",
            LocalDate.now().minusYears(50)).isEmpty());
    }

    @Test
    void shouldRejectFutureBirthDatesWithSpecificValidationMessage() {
        Set<ConstraintViolation<PetFieldsDto>> violations = validator.validateValue(
            PetFieldsDto.class, "birthDate", LocalDate.now().plusDays(1));

        assertEquals(1, violations.size());
        assertEquals("Birth date cannot be in the future", violations.iterator().next().getMessage());
    }

    @Test
    void shouldRejectBirthDatesOlderThanFiftyYears() {
        Set<ConstraintViolation<PetFieldsDto>> violations = validator.validateValue(
            PetFieldsDto.class, "birthDate", LocalDate.now().minusYears(50).minusDays(1));

        assertEquals(1, violations.size());
        assertEquals("Birth date cannot be older than 50 years", violations.iterator().next().getMessage());
    }
}
