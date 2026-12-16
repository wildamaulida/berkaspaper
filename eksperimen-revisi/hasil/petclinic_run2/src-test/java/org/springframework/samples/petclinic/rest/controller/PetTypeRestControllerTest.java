package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.mapper.PetTypeMapper;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class PetTypeRestControllerTest {

    private ClinicService clinicService;
    private PetTypeMapper petTypeMapper;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        this.clinicService = mock(ClinicService.class);
        this.petTypeMapper = mock(PetTypeMapper.class);
        this.mockMvc = MockMvcBuilders.standaloneSetup(
            new PetTypeRestController(this.clinicService, this.petTypeMapper)).build();
    }

    @Test
    void shouldReturnPetTypeOverHttp() throws Exception {
        // Arrange
        PetType petType = new PetType();
        petType.setId(1);
        petType.setName("cat");
        PetTypeDto dto = dto(1, "cat");
        when(this.clinicService.findPetTypeById(1)).thenReturn(petType);
        when(this.petTypeMapper.toPetTypeDto(petType)).thenReturn(dto);

        // Act and Assert
        this.mockMvc.perform(get("/api/pettypes/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("cat"));
    }

    @Test
    void shouldReturnNotFoundWhenPetTypeIsMissing() throws Exception {
        // Arrange
        when(this.clinicService.findPetTypeById(99)).thenReturn(null);

        // Act and Assert
        this.mockMvc.perform(get("/api/pettypes/99"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnNotFoundWhenPetTypeListIsEmpty() throws Exception {
        // Arrange
        when(this.clinicService.findAllPetTypes()).thenReturn(List.of());

        // Act and Assert
        this.mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnPetTypeListOverHttp() throws Exception {
        // Arrange
        PetType petType = new PetType();
        petType.setId(2);
        petType.setName("rabbit");
        when(this.clinicService.findAllPetTypes()).thenReturn(List.of(petType));
        when(this.petTypeMapper.toPetTypeDtos(any())).thenReturn(List.of(dto(2, "rabbit")));

        // Act and Assert
        this.mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(2))
            .andExpect(jsonPath("$[0].name").value("rabbit"));
        verify(this.clinicService).findAllPetTypes();
        verify(this.petTypeMapper).toPetTypeDtos(any());
    }

    @Test
    void shouldCreatePetTypeAndReturnLocation() throws Exception {
        // Arrange
        PetType petType = new PetType();
        petType.setId(5);
        petType.setName("cat");
        when(this.petTypeMapper.toPetType(any(PetTypeFieldsDto.class))).thenReturn(petType);
        when(this.petTypeMapper.toPetTypeDto(petType)).thenReturn(dto(5, "cat"));

        // Act and Assert
        this.mockMvc.perform(post("/api/pettypes")
                .contentType(APPLICATION_JSON)
                .content("{\"name\":\"cat\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/pettypes/5"))
            .andExpect(jsonPath("$.name").value("cat"));
        verify(this.clinicService).savePetType(petType);
    }

    @Test
    void shouldUpdateExistingPetType() throws Exception {
        // Arrange
        PetType petType = new PetType();
        petType.setId(1);
        when(this.clinicService.findPetTypeById(1)).thenReturn(petType);

        // Act and Assert
        this.mockMvc.perform(put("/api/pettypes/1")
                .contentType(APPLICATION_JSON)
                .content("{\"id\":1,\"name\":\"dog\"}"))
            .andExpect(status().isNoContent());
        assertEquals("dog", petType.getName());
        verify(this.clinicService).savePetType(petType);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingPetType() throws Exception {
        // Arrange
        when(this.clinicService.findPetTypeById(99)).thenReturn(null);

        // Act and Assert
        this.mockMvc.perform(put("/api/pettypes/99")
                .contentType(APPLICATION_JSON)
                .content("{\"id\":99,\"name\":\"dog\"}"))
            .andExpect(status().isNotFound());
    }

    @Test
    void shouldDeleteExistingPetType() throws Exception {
        // Arrange
        PetType petType = new PetType();
        when(this.clinicService.findPetTypeById(1)).thenReturn(petType);

        // Act and Assert
        this.mockMvc.perform(delete("/api/pettypes/1"))
            .andExpect(status().isNoContent());
        verify(this.clinicService).deletePetType(petType);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingPetType() throws Exception {
        // Arrange
        when(this.clinicService.findPetTypeById(99)).thenReturn(null);

        // Act and Assert
        this.mockMvc.perform(delete("/api/pettypes/99"))
            .andExpect(status().isNotFound());
    }

    private PetTypeDto dto(int id, String name) {
        PetTypeDto dto = new PetTypeDto();
        dto.setId(id);
        dto.setName(name);
        return dto;
    }
}
