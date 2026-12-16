package org.springframework.samples.petclinic.rest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class PetRestControllerTest {

    @Mock private ClinicService clinicService;
    @Mock private PetMapper petMapper;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new PetRestController(clinicService, petMapper)).build();
    }

    @Test
    void shouldReturnPetAndNotFoundWhenAbsent() throws Exception {
        Pet pet = new Pet();
        PetDto dto = new PetDto().id(4).name("Milo");
        when(clinicService.findPetById(4)).thenReturn(pet);
        when(petMapper.toPetDto(pet)).thenReturn(dto);
        when(clinicService.findPetById(404)).thenReturn(null);
        when(petMapper.toPetDto(null)).thenReturn(null);

        mockMvc.perform(get("/api/pets/4"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(4))
            .andExpect(jsonPath("$.name").value("Milo"));
        mockMvc.perform(get("/api/pets/404")).andExpect(status().isNotFound());
    }

    @Test
    void shouldListPetsAndReturnNotFoundWhenEmpty() throws Exception {
        Pet pet = new Pet();
        when(clinicService.findAllPets()).thenReturn(List.of(pet));
        when(petMapper.toPetsDto(List.of(pet))).thenReturn(List.of(new PetDto().id(2).name("Paws")));

        mockMvc.perform(get("/api/pets"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].name").value("Paws"));

        when(clinicService.findAllPets()).thenReturn(List.of());
        mockMvc.perform(get("/api/pets")).andExpect(status().isNotFound());
    }

    @Test
    void shouldUpdateExistingPetAndDeleteExistingPetOnly() throws Exception {
        Pet pet = new Pet();
        when(clinicService.findPetById(7)).thenReturn(pet);
        when(clinicService.findPetById(8)).thenReturn(null);
        PetType updatedType = new PetType();
        updatedType.setName("dog");
        when(petMapper.toPetType(any(PetTypeDto.class))).thenReturn(updatedType);

        mockMvc.perform(put("/api/pets/7").contentType("application/json")
                .content("{\"id\":7,\"name\":\"Milo\",\"birthDate\":\"2021-02-03\","
                    + "\"type\":{\"id\":2,\"name\":\"dog\"}}"))
            .andExpect(status().isNoContent());
        verify(clinicService).savePet(pet);
        org.assertj.core.api.Assertions.assertThat(pet.getName()).isEqualTo("Milo");
        org.assertj.core.api.Assertions.assertThat(pet.getBirthDate()).isEqualTo(LocalDate.of(2021, 2, 3));
        org.assertj.core.api.Assertions.assertThat(pet.getType()).isSameAs(updatedType);

        mockMvc.perform(put("/api/pets/8").contentType("application/json")
                .content("{\"id\":8,\"name\":\"Milo\",\"birthDate\":\"2021-02-03\","
                    + "\"type\":{\"id\":2,\"name\":\"dog\"}}"))
            .andExpect(status().isNotFound());
        verify(clinicService, times(1)).savePet(pet);

        mockMvc.perform(delete("/api/pets/7")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/pets/8")).andExpect(status().isNotFound());
        verify(clinicService).deletePet(pet);
    }
}
