package org.springframework.samples.petclinic;

import java.time.LocalDate;

import jakarta.validation.Validator;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.samples.petclinic.mapper.OwnerMapper;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles({"h2", "spring-data-jpa"})
class IntegrationTechniqueSpikeTest {

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private OwnerMapper ownerMapper;

    @Autowired
    private Validator validator;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OpenAPI openApi;

    @Test
    void shouldLoadSeedOwnerFromInMemoryRepository() {
        Owner owner = ownerRepository.findById(1);

        assertEquals("George", owner.getFirstName());
        assertEquals("Franklin", owner.getLastName());
        assertFalse(owner.getPets().isEmpty());
    }

    @Test
    void shouldReturnSeedOwnerThroughService() {
        Owner owner = clinicService.findOwnerById(1);

        assertEquals("George", owner.getFirstName());
        assertEquals("Franklin", owner.getLastName());
    }

    @Test
    void shouldReturnOwnerDetailsFromHttpEndpoint() throws Exception {
        mockMvc.perform(get("/api/owners/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("George"))
            .andExpect(jsonPath("$.lastName").value("Franklin"));
    }

    @Test
    void shouldMapOwnerAndCreateApplicationConfigurationBean() {
        Owner owner = clinicService.findOwnerById(1);
        OwnerDto ownerDto = ownerMapper.toOwnerDto(owner);

        assertEquals("George", ownerDto.getFirstName());
        assertEquals("Franklin", ownerDto.getLastName());
        assertEquals("REST Petclinic backend API documentation", openApi.getInfo().getTitle());
    }

    @Test
    void shouldRejectFuturePetBirthDateThroughSpringValidator() {
        PetFieldsDto pet = new PetFieldsDto();
        pet.setBirthDate(LocalDate.now().plusDays(1));

        assertTrue(validator.validate(pet).stream().anyMatch(violation ->
            "birthDate".equals(violation.getPropertyPath().toString())
                && "Birth date cannot be in the future".equals(violation.getMessage())));
    }
}
