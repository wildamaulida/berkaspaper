package org.springframework.samples.petclinic.rest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anySet;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.never;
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
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.mapper.VetMapper;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class VetRestControllerTest {

    @Mock private ClinicService clinicService;
    @Mock private VetMapper vetMapper;
    @Mock private SpecialtyMapper specialtyMapper;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(
            new VetRestController(clinicService, vetMapper, specialtyMapper)).build();
    }

    @Test
    void shouldListAndRetrieveVetsAndReportMissingVet() throws Exception {
        Vet vet = new Vet();
        when(clinicService.findAllVets()).thenReturn(List.of(vet));
        when(vetMapper.toVetDtos(List.of(vet))).thenReturn(List.of(new VetDto().id(2).firstName("James")));
        when(clinicService.findVetById(2)).thenReturn(vet);
        when(vetMapper.toVetDto(vet)).thenReturn(new VetDto().id(2).firstName("James").lastName("Carter"));
        when(clinicService.findVetById(404)).thenReturn(null);

        mockMvc.perform(get("/api/vets"))
            .andExpect(status().isOk()).andExpect(jsonPath("$[0].firstName").value("James"));
        mockMvc.perform(get("/api/vets/2"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.lastName").value("Carter"));
        mockMvc.perform(get("/api/vets/404")).andExpect(status().isNotFound());

        when(clinicService.findAllVets()).thenReturn(List.of());
        when(vetMapper.toVetDtos(List.of())).thenReturn(List.of());
        mockMvc.perform(get("/api/vets")).andExpect(status().isNotFound());
    }

    @Test
    void shouldResolveSubmittedSpecialtiesBeforeSavingNewVet() throws Exception {
        Vet vet = new Vet();
        Specialty requested = new Specialty();
        requested.setName("surgery");
        vet.addSpecialty(requested);
        Specialty persisted = new Specialty();
        persisted.setId(5);
        persisted.setName("surgery");
        when(vetMapper.toVet(any(VetDto.class))).thenReturn(vet);
        when(clinicService.findSpecialtiesByNameIn(Set.of("surgery"))).thenReturn(List.of(persisted));
        doAnswer(invocation -> {
            ((Vet) invocation.getArgument(0)).setId(9);
            return null;
        }).when(clinicService).saveVet(any(Vet.class));
        when(vetMapper.toVetDto(vet)).thenReturn(new VetDto().id(9).firstName("James")
            .lastName("Carter").specialties(List.of(new SpecialtyDto().id(5).name("surgery"))));

        mockMvc.perform(post("/api/vets").contentType("application/json")
                .content("{\"firstName\":\"James\",\"lastName\":\"Carter\","
                    + "\"specialties\":[{\"id\":5,\"name\":\"surgery\"}]}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/vets/9"))
            .andExpect(jsonPath("$.specialties[0].name").value("surgery"));

        verify(clinicService).findSpecialtiesByNameIn(Set.of("surgery"));
        verify(clinicService).saveVet(vet);
        org.assertj.core.api.Assertions.assertThat(vet.getSpecialties()).containsExactly(persisted);
    }

    @Test
    void shouldSkipSpecialtyLookupsWhenVetHasNoSpecialties() throws Exception {
        Vet newVet = new Vet();
        Vet updatedVet = new Vet();
        Specialty existingSpecialty = new Specialty();
        existingSpecialty.setName("dentistry");
        updatedVet.addSpecialty(existingSpecialty);
        when(vetMapper.toVet(any(VetDto.class))).thenReturn(newVet);
        when(clinicService.findVetById(11)).thenReturn(updatedVet);
        when(specialtyMapper.toSpecialtys(any())).thenReturn(List.of());
        when(vetMapper.toVetDto(newVet)).thenReturn(new VetDto().id(10).firstName("James").lastName("Carter"));
        when(vetMapper.toVetDto(updatedVet)).thenReturn(new VetDto().id(11).firstName("Helen").lastName("Leary"));
        doAnswer(invocation -> {
            ((Vet) invocation.getArgument(0)).setId(10);
            return null;
        }).when(clinicService).saveVet(any(Vet.class));

        mockMvc.perform(post("/api/vets").contentType("application/json")
                .content("{\"firstName\":\"James\",\"lastName\":\"Carter\",\"specialties\":[]}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/vets/10"));
        mockMvc.perform(put("/api/vets/11").contentType("application/json")
                .content("{\"id\":11,\"firstName\":\"Helen\",\"lastName\":\"Leary\",\"specialties\":[]}"))
            .andExpect(status().isNoContent());

        verify(clinicService, never()).findSpecialtiesByNameIn(anySet());
        verify(clinicService).saveVet(newVet);
        verify(clinicService).saveVet(updatedVet);
        org.assertj.core.api.Assertions.assertThat(updatedVet.getSpecialties()).isEmpty();
    }

    @Test
    void shouldUpdateVetSpecialtiesAndDeleteOnlyExistingVets() throws Exception {
        Vet vet = new Vet();
        Specialty previousSpecialty = new Specialty();
        previousSpecialty.setName("dentistry");
        vet.addSpecialty(previousSpecialty);
        when(clinicService.findVetById(3)).thenReturn(vet);
        when(clinicService.findVetById(4)).thenReturn(null);
        Specialty requestedSpecialty = new Specialty();
        requestedSpecialty.setName("surgery");
        Specialty persistedSpecialty = new Specialty();
        persistedSpecialty.setName("surgery");
        when(specialtyMapper.toSpecialtys(any())).thenReturn(List.of(requestedSpecialty));
        when(clinicService.findSpecialtiesByNameIn(anySet())).thenReturn(List.of(persistedSpecialty));
        when(vetMapper.toVetDto(vet)).thenReturn(new VetDto().id(3).firstName("Helen").lastName("Leary"));

        mockMvc.perform(put("/api/vets/3").contentType("application/json")
                .content("{\"id\":3,\"firstName\":\"Helen\",\"lastName\":\"Leary\","
                    + "\"specialties\":[{\"name\":\"surgery\"}]}"))
            .andExpect(status().isNoContent());
        verify(clinicService).saveVet(vet);
        org.assertj.core.api.Assertions.assertThat(vet.getFirstName()).isEqualTo("Helen");
        org.assertj.core.api.Assertions.assertThat(vet.getLastName()).isEqualTo("Leary");
        org.assertj.core.api.Assertions.assertThat(vet.getSpecialties()).containsExactly(persistedSpecialty);

        mockMvc.perform(put("/api/vets/4").contentType("application/json")
                .content("{\"id\":4,\"firstName\":\"Helen\",\"lastName\":\"Leary\",\"specialties\":[]}"))
            .andExpect(status().isNotFound());
        verify(clinicService, times(1)).saveVet(vet);

        mockMvc.perform(delete("/api/vets/3")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/vets/4")).andExpect(status().isNotFound());
        verify(clinicService).deleteVet(vet);
    }
}
