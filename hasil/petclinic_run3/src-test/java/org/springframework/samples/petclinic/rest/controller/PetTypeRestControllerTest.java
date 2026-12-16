package org.springframework.samples.petclinic.rest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.mapper.PetTypeMapper;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class PetTypeRestControllerTest {

    @Mock private ClinicService clinicService;
    @Mock private PetTypeMapper petTypeMapper;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new PetTypeRestController(clinicService, petTypeMapper)).build();
    }

    @Test
    void shouldListAndRetrievePetTypes() throws Exception {
        PetType type = new PetType();
        when(clinicService.findAllPetTypes()).thenReturn(List.of(type));
        when(petTypeMapper.toPetTypeDtos(List.of(type))).thenReturn(List.of(new PetTypeDto().id(2).name("cat")));
        when(clinicService.findPetTypeById(2)).thenReturn(type);
        when(petTypeMapper.toPetTypeDto(type)).thenReturn(new PetTypeDto().id(2).name("cat"));
        when(clinicService.findPetTypeById(404)).thenReturn(null);

        mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("cat"));
        mockMvc.perform(get("/api/pettypes/2"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(2));
        mockMvc.perform(get("/api/pettypes/404")).andExpect(status().isNotFound());

        when(clinicService.findAllPetTypes()).thenReturn(List.of());
        mockMvc.perform(get("/api/pettypes")).andExpect(status().isNotFound());
    }

    @Test
    void shouldCreatePetTypeWithLocationAndRejectInvalidBody() throws Exception {
        PetType type = new PetType();
        doAnswer(invocation -> {
            ((PetType) invocation.getArgument(0)).setId(11);
            return null;
        }).when(clinicService).savePetType(any(PetType.class));
        when(petTypeMapper.toPetType(any(PetTypeFieldsDto.class))).thenReturn(type);
        when(petTypeMapper.toPetTypeDto(type)).thenReturn(new PetTypeDto().id(11).name("cat"));

        mockMvc.perform(post("/api/pettypes").contentType("application/json").content("{\"name\":\"cat\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/pettypes/11"))
            .andExpect(jsonPath("$.name").value("cat"));
        verify(clinicService).savePetType(type);

        mockMvc.perform(post("/api/pettypes").contentType("application/json").content("{\"name\":\"\"}"))
            .andExpect(status().isBadRequest());
    }

    @Test
    void shouldUpdateAndDeleteExistingTypeOnly() throws Exception {
        PetType type = new PetType();
        when(clinicService.findPetTypeById(6)).thenReturn(type);
        when(clinicService.findPetTypeById(9)).thenReturn(null);

        mockMvc.perform(put("/api/pettypes/6").contentType("application/json")
                .content("{\"id\":6,\"name\":\"bird\"}"))
            .andExpect(status().isNoContent());
        verify(clinicService).savePetType(type);
        org.assertj.core.api.Assertions.assertThat(type.getName()).isEqualTo("bird");
        mockMvc.perform(put("/api/pettypes/9").contentType("application/json")
                .content("{\"id\":9,\"name\":\"bird\"}"))
            .andExpect(status().isNotFound());
        verify(clinicService, times(1)).savePetType(type);

        mockMvc.perform(delete("/api/pettypes/6")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/pettypes/9")).andExpect(status().isNotFound());
        verify(clinicService).deletePetType(type);
    }
}
