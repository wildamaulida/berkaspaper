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

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.mapper.VisitMapper;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class VisitRestControllerTest {

    @Mock private ClinicService clinicService;
    @Mock private VisitMapper visitMapper;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new VisitRestController(clinicService, visitMapper)).build();
    }

    @Test
    void shouldListAndRetrieveVisitsAndReportMissingVisit() throws Exception {
        Visit visit = new Visit();
        when(clinicService.findAllVisits()).thenReturn(List.of(visit));
        when(visitMapper.toVisitsDto(List.of(visit))).thenReturn(List.of(
            new VisitDto().id(1).petId(2).description("checkup")));
        when(clinicService.findVisitById(1)).thenReturn(visit);
        when(visitMapper.toVisitDto(visit)).thenReturn(new VisitDto().id(1).petId(2).description("checkup"));
        when(clinicService.findVisitById(404)).thenReturn(null);

        mockMvc.perform(get("/api/visits"))
            .andExpect(status().isOk()).andExpect(jsonPath("$[0].description").value("checkup"));
        mockMvc.perform(get("/api/visits/1"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.petId").value(2));
        mockMvc.perform(get("/api/visits/404")).andExpect(status().isNotFound());
        when(clinicService.findAllVisits()).thenReturn(List.of());
        mockMvc.perform(get("/api/visits")).andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateVisitAndReturnLocation() throws Exception {
        Visit visit = new Visit();
        when(visitMapper.toVisit(any(VisitDto.class))).thenReturn(visit);
        doAnswer(invocation -> {
            ((Visit) invocation.getArgument(0)).setId(7);
            return null;
        }).when(clinicService).saveVisit(any(Visit.class));
        when(visitMapper.toVisitDto(visit))
            .thenReturn(new VisitDto().id(7).petId(3).date(java.time.LocalDate.of(2024, 4, 3)).description("checkup"));

        mockMvc.perform(post("/api/visits").contentType("application/json")
                .content("{\"date\":\"2024-04-03\",\"petId\":3,\"description\":\"checkup\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/visits/7"))
            .andExpect(jsonPath("$.description").value("checkup"));
        verify(clinicService).saveVisit(visit);
    }

    @Test
    void shouldUpdateAndDeleteOnlyExistingVisit() throws Exception {
        Visit visit = new Visit();
        when(clinicService.findVisitById(2)).thenReturn(visit);
        when(clinicService.findVisitById(3)).thenReturn(null);

        mockMvc.perform(put("/api/visits/2").contentType("application/json")
                .content("{\"date\":\"2024-05-04\",\"description\":\"follow up\"}"))
            .andExpect(status().isNoContent());
        verify(clinicService).saveVisit(visit);
        org.assertj.core.api.Assertions.assertThat(visit.getDescription()).isEqualTo("follow up");
        org.assertj.core.api.Assertions.assertThat(visit.getDate()).isEqualTo(LocalDate.of(2024, 5, 4));
        mockMvc.perform(put("/api/visits/3").contentType("application/json")
                .content("{\"date\":\"2024-05-04\",\"description\":\"follow up\"}"))
            .andExpect(status().isNotFound());
        verify(clinicService, times(1)).saveVisit(visit);

        mockMvc.perform(delete("/api/visits/2")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/visits/3")).andExpect(status().isNotFound());
        verify(clinicService).deleteVisit(visit);
    }
}
