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
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class SpecialtyRestControllerTest {

    @Mock private ClinicService clinicService;
    @Mock private SpecialtyMapper specialtyMapper;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new SpecialtyRestController(clinicService, specialtyMapper)).build();
    }

    @Test
    void shouldListAndRetrieveSpecialties() throws Exception {
        Specialty specialty = new Specialty();
        when(clinicService.findAllSpecialties()).thenReturn(List.of(specialty));
        when(specialtyMapper.toSpecialtyDtos(List.of(specialty)))
            .thenReturn(List.of(new SpecialtyDto().id(1).name("surgery")));
        when(clinicService.findSpecialtyById(1)).thenReturn(specialty);
        when(specialtyMapper.toSpecialtyDto(specialty)).thenReturn(new SpecialtyDto().id(1).name("surgery"));
        when(clinicService.findSpecialtyById(404)).thenReturn(null);

        mockMvc.perform(get("/api/specialties"))
            .andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("surgery"));
        mockMvc.perform(get("/api/specialties/1"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
        mockMvc.perform(get("/api/specialties/404")).andExpect(status().isNotFound());

        when(clinicService.findAllSpecialties()).thenReturn(List.of());
        mockMvc.perform(get("/api/specialties")).andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateSpecialtyAndSetLocation() throws Exception {
        Specialty specialty = new Specialty();
        doAnswer(invocation -> {
            ((Specialty) invocation.getArgument(0)).setId(13);
            return null;
        }).when(clinicService).saveSpecialty(any(Specialty.class));
        when(specialtyMapper.toSpecialty(any(SpecialtyDto.class))).thenReturn(specialty);
        when(specialtyMapper.toSpecialtyDto(specialty)).thenReturn(new SpecialtyDto().id(13).name("surgery"));

        mockMvc.perform(post("/api/specialties").contentType("application/json")
                .content("{\"id\":null,\"name\":\"surgery\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/specialties/13"))
            .andExpect(jsonPath("$.name").value("surgery"));

        verify(clinicService).saveSpecialty(specialty);
    }

    @Test
    void shouldUpdateAndDeleteExistingSpecialtyOnly() throws Exception {
        Specialty specialty = new Specialty();
        when(clinicService.findSpecialtyById(3)).thenReturn(specialty);
        when(clinicService.findSpecialtyById(4)).thenReturn(null);

        mockMvc.perform(put("/api/specialties/3").contentType("application/json")
                .content("{\"id\":3,\"name\":\"radiology\"}"))
            .andExpect(status().isNoContent());
        verify(clinicService).saveSpecialty(specialty);
        org.assertj.core.api.Assertions.assertThat(specialty.getName()).isEqualTo("radiology");
        mockMvc.perform(put("/api/specialties/4").contentType("application/json")
                .content("{\"id\":4,\"name\":\"radiology\"}"))
            .andExpect(status().isNotFound());
        verify(clinicService, times(1)).saveSpecialty(specialty);

        mockMvc.perform(delete("/api/specialties/3")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/specialties/4")).andExpect(status().isNotFound());
        verify(clinicService).deleteSpecialty(specialty);
    }
}
