package org.springframework.samples.petclinic.rest.controller;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.mapper.VisitMapper;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ControllerBehaviorTests {

    @Test
    void petControllerReturnsNotFoundForMissingPetAndList() {
        ClinicService service = mock(ClinicService.class);
        PetMapper mapper = mock(PetMapper.class);
        PetRestController controller = new PetRestController(service, mapper);
        when(service.findPetById(99)).thenReturn(null);
        when(service.findAllPets()).thenReturn(List.of());
        when(mapper.toPetsDto(List.of())).thenReturn(List.of());

        assertThat(controller.getPet(99).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(controller.listPets().getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        verify(service).findPetById(99);
        verify(service).findAllPets();
    }

    @Test
    void petControllerUpdatesExistingPetAndDeletesIt() {
        ClinicService service = mock(ClinicService.class);
        PetMapper mapper = mock(PetMapper.class);
        PetRestController controller = new PetRestController(service, mapper);
        Pet pet = new Pet();
        pet.setId(7);
        PetDto dto = new PetDto();
        dto.setName("Milo");
        dto.setBirthDate(LocalDate.of(2020, 1, 1));
        dto.setType(new PetTypeDto().name("Dog"));
        when(service.findPetById(7)).thenReturn(pet);
        when(mapper.toPetType(dto.getType())).thenReturn(new PetType());
        when(mapper.toPetDto(pet)).thenReturn(dto);

        assertThat(controller.updatePet(7, dto).getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(controller.deletePet(7).getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(pet.getName()).isEqualTo("Milo");
        verify(service).savePet(pet);
        verify(service).deletePet(pet);
    }

    @Test
    void specialtyControllerReturnsNotFoundForEmptyAndMissingData() {
        ClinicService service = mock(ClinicService.class);
        SpecialtyMapper mapper = mock(SpecialtyMapper.class);
        SpecialtyRestController controller = new SpecialtyRestController(service, mapper);
        when(service.findAllSpecialties()).thenReturn(List.of());
        when(mapper.toSpecialtyDtos(List.of())).thenReturn(List.of());
        when(service.findSpecialtyById(5)).thenReturn(null);

        assertThat(controller.listSpecialties().getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(controller.getSpecialty(5).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void specialtyControllerCreatesAndDeletesSpecialty() {
        ClinicService service = mock(ClinicService.class);
        SpecialtyMapper mapper = mock(SpecialtyMapper.class);
        SpecialtyRestController controller = new SpecialtyRestController(service, mapper);
        SpecialtyDto dto = new SpecialtyDto().name("Dentistry");
        Specialty specialty = new Specialty();
        specialty.setId(4);
        specialty.setName("Dentistry");
        when(mapper.toSpecialty(dto)).thenReturn(specialty);
        when(mapper.toSpecialtyDto(specialty)).thenReturn(dto);
        when(service.findSpecialtyById(4)).thenReturn(specialty);

        var created = controller.addSpecialty(dto);
        var deleted = controller.deleteSpecialty(4);

        assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(created.getHeaders().getLocation()).hasToString("/api/specialties/4");
        assertThat(deleted.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        verify(service).saveSpecialty(specialty);
        verify(service).deleteSpecialty(specialty);
    }

    @Test
    void visitControllerHandlesMissingAndExistingVisits() {
        ClinicService service = mock(ClinicService.class);
        VisitMapper mapper = mock(VisitMapper.class);
        VisitRestController controller = new VisitRestController(service, mapper);
        when(service.findVisitById(8)).thenReturn(null);
        when(service.findAllVisits()).thenReturn(List.of());

        assertThat(controller.getVisit(8).getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(controller.listVisits().getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);

        Visit visit = new Visit();
        visit.setId(8);
        VisitFieldsDto fields = new VisitFieldsDto();
        fields.setDate(LocalDate.of(2024, 1, 1));
        fields.setDescription("check");
        when(service.findVisitById(8)).thenReturn(visit);
        when(mapper.toVisitDto(visit)).thenReturn(new VisitDto().id(8).description("check").petId(2));

        assertThat(controller.updateVisit(8, fields).getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(controller.deleteVisit(8).getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        verify(service).saveVisit(visit);
        verify(service).deleteVisit(visit);
    }

    @Test
    void bindingErrorsResponseCollectsFieldErrors() {
        var response = new BindingErrorsResponse();
        var error = new BindingErrorsResponse.BindingError();
        error.setFieldName("name");
        error.setErrorMessage("required");

        response.addError(error);

        assertThat(response.toJSON()).contains("name", "required");
    }
}
