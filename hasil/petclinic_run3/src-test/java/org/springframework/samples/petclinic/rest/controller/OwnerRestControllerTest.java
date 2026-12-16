package org.springframework.samples.petclinic.rest.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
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
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.mapper.OwnerMapper;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.mapper.VisitMapper;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
import org.springframework.samples.petclinic.rest.dto.OwnerPageDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class OwnerRestControllerTest {

    @Mock
    private ClinicService clinicService;
    @Mock
    private OwnerMapper ownerMapper;
    @Mock
    private PetMapper petMapper;
    @Mock
    private VisitMapper visitMapper;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(
            new OwnerRestController(clinicService, ownerMapper, petMapper, visitMapper)).build();
    }

    @Test
    void shouldReturnEmptyRequestOutsideHttpDispatch() {
        OwnerRestController controller = new OwnerRestController(clinicService, ownerMapper, petMapper, visitMapper);

        assertThat(controller.getRequest()).isEmpty();
    }

    @Test
    void shouldFilterOwnersByLastNameAndReturnTheirDetails() throws Exception {
        Owner owner = new Owner();
        owner.setFirstName("George");
        owner.setLastName("Franklin");
        OwnerDto dto = ownerDto(1, "George", "Franklin");
        when(clinicService.findOwnerByLastName("Franklin")).thenReturn(List.of(owner));
        when(ownerMapper.toOwnerDtoCollection(List.of(owner))).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/owners").param("lastName", "Franklin"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].firstName").value("George"))
            .andExpect(jsonPath("$[0].lastName").value("Franklin"));

        verify(clinicService).findOwnerByLastName("Franklin");
    }

    @Test
    void shouldReturnNotFoundWhenNoOwnersMatch() throws Exception {
        when(clinicService.findAllOwners()).thenReturn(List.of());

        mockMvc.perform(get("/api/owners"))
            .andExpect(status().isNotFound());

        verify(ownerMapper, never()).toOwnerDtoCollection(any());
    }

    @Test
    void shouldReturnRequestedOwnerAndNotFoundForMissingOwner() throws Exception {
        Owner owner = new Owner();
        when(clinicService.findOwnerById(3)).thenReturn(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(ownerDto(3, "Mary", "Smith"));
        when(clinicService.findOwnerById(404)).thenReturn(null);

        mockMvc.perform(get("/api/owners/3"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(3))
            .andExpect(jsonPath("$.firstName").value("Mary"));
        mockMvc.perform(get("/api/owners/404")).andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateOwnerAndReturnResourceLocation() throws Exception {
        Owner owner = new Owner();
        doAnswer(invocation -> {
            ((Owner) invocation.getArgument(0)).setId(17);
            return null;
        }).when(clinicService).saveOwner(any(Owner.class));
        when(ownerMapper.toOwner(any(OwnerFieldsDto.class))).thenReturn(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(ownerDto(17, "George", "Franklin"));

        mockMvc.perform(post("/api/owners").contentType("application/json")
                .content("""
                    {"firstName":"George","lastName":"Franklin","address":"1 Main St",
                     "city":"Madison","telephone":"6085551023"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/owners/17"))
            .andExpect(jsonPath("$.id").value(17))
            .andExpect(jsonPath("$.lastName").value("Franklin"));

        verify(clinicService).saveOwner(owner);
    }

    @Test
    void shouldRejectInvalidOwnerBodyBeforeSaving() throws Exception {
        mockMvc.perform(post("/api/owners").contentType("application/json")
                .content("{\"firstName\":\"George\",\"lastName\":\"\",\"address\":\"1 Main St\","
                    + "\"city\":\"Madison\",\"telephone\":\"6085551023\"}"))
            .andExpect(status().isBadRequest());

        verify(clinicService, never()).saveOwner(any(Owner.class));
    }

    @Test
    void shouldUpdateAndDeleteExistingOwnerButNotSaveOrDeleteMissingOwners() throws Exception {
        Owner owner = new Owner();
        when(clinicService.findOwnerById(5)).thenReturn(owner);
        when(clinicService.findOwnerById(9)).thenReturn(null);

        mockMvc.perform(put("/api/owners/5").contentType("application/json")
                .content("""
                    {"firstName":"Helen","lastName":"Leary","address":"2 Oak Rd",
                     "city":"Madison","telephone":"6085550000"}
                    """))
            .andExpect(status().isNoContent());
        verify(clinicService).saveOwner(owner);
        org.assertj.core.api.Assertions.assertThat(owner.getFirstName()).isEqualTo("Helen");
        org.assertj.core.api.Assertions.assertThat(owner.getLastName()).isEqualTo("Leary");
        org.assertj.core.api.Assertions.assertThat(owner.getAddress()).isEqualTo("2 Oak Rd");
        org.assertj.core.api.Assertions.assertThat(owner.getCity()).isEqualTo("Madison");
        org.assertj.core.api.Assertions.assertThat(owner.getTelephone()).isEqualTo("6085550000");

        mockMvc.perform(put("/api/owners/9").contentType("application/json")
                .content("""
                    {"firstName":"Helen","lastName":"Leary","address":"2 Oak Rd",
                     "city":"Madison","telephone":"6085550000"}
                    """))
            .andExpect(status().isNotFound());
        verify(clinicService, times(1)).saveOwner(owner);

        mockMvc.perform(delete("/api/owners/5")).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/owners/9")).andExpect(status().isNotFound());
        verify(clinicService).deleteOwner(owner);
    }

    @Test
    void shouldAddPetAndVisitForOwnerAndSetResourceLocations() throws Exception {
        Owner owner = new Owner();
        when(clinicService.findOwnerById(8)).thenReturn(owner);
        Pet pet = new Pet();
        PetType petType = new PetType();
        petType.setName("cat");
        pet.setType(petType);
        doAnswer(invocation -> {
            ((Pet) invocation.getArgument(0)).setId(21);
            return null;
        }).when(clinicService).savePet(any(Pet.class));
        when(petMapper.toPet(any(PetFieldsDto.class))).thenReturn(pet);
        when(petMapper.toPetDto(pet)).thenReturn(new PetDto().id(21).name("Milo"));

        mockMvc.perform(post("/api/owners/8/pets").contentType("application/json")
                .content("{\"name\":\"Milo\",\"birthDate\":\"2020-01-02\",\"type\":{\"id\":1,\"name\":\"cat\"}}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/pets/21"))
            .andExpect(jsonPath("$.name").value("Milo"));
        verify(clinicService).savePet(pet);
        org.assertj.core.api.Assertions.assertThat(pet.getOwner()).isSameAs(owner);
        org.assertj.core.api.Assertions.assertThat(owner.getId()).isEqualTo(8);
        org.assertj.core.api.Assertions.assertThat(pet.getType().getName()).isNull();
        mockMvc.perform(post("/api/owners/9/pets").contentType("application/json")
                .content("{\"name\":\"Milo\",\"birthDate\":\"2020-01-02\",\"type\":{\"id\":1,\"name\":\"cat\"}}"))
            .andExpect(status().isNotFound());
        verify(petMapper, times(1)).toPet(any(PetFieldsDto.class));
        verify(clinicService, times(1)).savePet(pet);

        Visit visit = new Visit();
        doAnswer(invocation -> {
            ((Visit) invocation.getArgument(0)).setId(22);
            return null;
        }).when(clinicService).saveVisit(any(Visit.class));
        when(visitMapper.toVisit(any(VisitFieldsDto.class))).thenReturn(visit);
        when(visitMapper.toVisitDto(visit)).thenReturn(new VisitDto().id(22).petId(12).description("checkup"));

        mockMvc.perform(post("/api/owners/8/pets/12/visits").contentType("application/json")
                .content("{\"date\":\"2024-04-03\",\"description\":\"checkup\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/visits/22"))
            .andExpect(jsonPath("$.description").value("checkup"));
        verify(clinicService).saveVisit(visit);
        org.assertj.core.api.Assertions.assertThat(visit.getPet().getId()).isEqualTo(12);
    }

    @Test
    void shouldFindAndUpdateOnlyPetsBelongingToAnExistingOwner() throws Exception {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setId(6);
        pet.setName("Milo");
        owner.addPet(pet);
        when(clinicService.findOwnerById(1)).thenReturn(owner);
        when(clinicService.findOwnerById(2)).thenReturn(null);
        when(clinicService.findPetById(6)).thenReturn(pet);
        when(clinicService.findPetById(9)).thenReturn(null);
        when(petMapper.toPetDto(pet)).thenReturn(new PetDto().id(6).name("Milo"));
        PetType updatedType = new PetType();
        updatedType.setName("dog");
        when(petMapper.toPetType(any(PetTypeDto.class))).thenReturn(updatedType);

        mockMvc.perform(get("/api/owners/1/pets/6"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(6))
            .andExpect(jsonPath("$.name").value("Milo"));
        mockMvc.perform(get("/api/owners/1/pets/9")).andExpect(status().isNotFound());
        mockMvc.perform(get("/api/owners/2/pets/6")).andExpect(status().isNotFound());

        mockMvc.perform(put("/api/owners/1/pets/6").contentType("application/json")
                .content("{\"name\":\"Milo Updated\",\"birthDate\":\"2021-01-01\","
                    + "\"type\":{\"id\":2,\"name\":\"dog\"}}"))
            .andExpect(status().isNoContent());
        org.assertj.core.api.Assertions.assertThat(pet.getName()).isEqualTo("Milo Updated");
        org.assertj.core.api.Assertions.assertThat(pet.getBirthDate()).isEqualTo(LocalDate.of(2021, 1, 1));
        org.assertj.core.api.Assertions.assertThat(pet.getType()).isSameAs(updatedType);
        verify(clinicService, times(1)).savePet(pet);

        mockMvc.perform(put("/api/owners/1/pets/9").contentType("application/json")
                .content("{\"name\":\"Milo Updated\",\"birthDate\":\"2021-01-01\","
                    + "\"type\":{\"id\":2,\"name\":\"dog\"}}"))
            .andExpect(status().isNotFound());
        mockMvc.perform(put("/api/owners/2/pets/6").contentType("application/json")
                .content("{\"name\":\"Milo Updated\",\"birthDate\":\"2021-01-01\","
                    + "\"type\":{\"id\":2,\"name\":\"dog\"}}"))
            .andExpect(status().isNotFound());
        verify(clinicService, times(1)).savePet(pet);
    }

    @Test
    void shouldReturnOwnerPageWithPaginationMetadata() throws Exception {
        OwnerPageDto pageDto = new OwnerPageDto().page(1).size(5).totalElements(8L).totalPages(2);
        when(clinicService.findOwners(eq("Franklin"), any(PageRequest.class)))
            .thenReturn(new PageImpl<>(List.of(new Owner()), PageRequest.of(1, 5), 8));
        when(ownerMapper.toOwnerPageDto(any())).thenReturn(pageDto);

        mockMvc.perform(get("/api/v2/owners").param("lastName", "Franklin").param("page", "1").param("size", "5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page").value(1))
            .andExpect(jsonPath("$.size").value(5))
            .andExpect(jsonPath("$.totalElements").value(8));

        verify(clinicService).findOwners(eq("Franklin"), any(PageRequest.class));
    }

    @Test
    void shouldApplyDefaultPaginationWhenPageAndSizeAreOmitted() throws Exception {
        OwnerPageDto pageDto = new OwnerPageDto().page(0).size(20).totalElements(0L).totalPages(0);
        when(clinicService.findOwners(isNull(), any(PageRequest.class)))
            .thenReturn(new PageImpl<>(List.of(), PageRequest.of(0, 20), 0));
        when(ownerMapper.toOwnerPageDto(any())).thenReturn(pageDto);

        mockMvc.perform(get("/api/v2/owners"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page").value(0))
            .andExpect(jsonPath("$.size").value(20));

        OwnerRestController controller = new OwnerRestController(clinicService, ownerMapper, petMapper, visitMapper);
        org.assertj.core.api.Assertions.assertThat(controller.listOwnersPage(null, null, null).getBody().getSize())
            .isEqualTo(20);
        ArgumentCaptor<PageRequest> pageRequest = ArgumentCaptor.forClass(PageRequest.class);
        verify(clinicService, times(2)).findOwners(isNull(), pageRequest.capture());
        org.assertj.core.api.Assertions.assertThat(pageRequest.getAllValues())
            .allSatisfy(request -> {
                org.assertj.core.api.Assertions.assertThat(request.getPageNumber()).isZero();
                org.assertj.core.api.Assertions.assertThat(request.getPageSize()).isEqualTo(20);
            });
    }

    private OwnerDto ownerDto(int id, String firstName, String lastName) {
        return new OwnerDto().id(id).firstName(firstName).lastName(lastName)
            .address("1 Main St").city("Madison").telephone("6085551023");
    }
}
