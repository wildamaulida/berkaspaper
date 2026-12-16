package org.springframework.samples.petclinic.mapper;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PetMapperTest {

    private final PetMapper mapper = configuredMapper();

    private static PetMapper configuredMapper() {
        PetMapper mapper = Mappers.getMapper(PetMapper.class);
        ReflectionTestUtils.setField(mapper, "visitMapper", Mappers.getMapper(VisitMapper.class));
        return mapper;
    }

    @Test
    void shouldMapPetAndNestedTypeOwnerAndVisitsToDto() {
        // Arrange
        Pet pet = new Pet();
        pet.setId(7);
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2022, 4, 3));
        Owner owner = new Owner();
        owner.setId(9);
        pet.setOwner(owner);
        PetType type = new PetType();
        type.setId(2);
        type.setName("cat");
        pet.setType(type);
        Visit visit = new Visit();
        visit.setId(5);
        visit.setDate(LocalDate.of(2024, 1, 2));
        visit.setDescription("checkup");
        pet.addVisit(visit);

        // Act
        PetDto dto = this.mapper.toPetDto(pet);

        // Assert
        assertEquals(7, dto.getId());
        assertEquals("Milo", dto.getName());
        assertEquals(LocalDate.of(2022, 4, 3), dto.getBirthDate());
        assertEquals(9, dto.getOwnerId());
        assertEquals(2, dto.getType().getId());
        assertEquals("cat", dto.getType().getName());
        assertEquals(1, dto.getVisits().size());
        assertEquals(7, dto.getVisits().get(0).getPetId());
    }

    @Test
    void shouldMapDtoOwnerIdToNestedOwnerAndMapPetFieldsWithoutIdentity() {
        // Arrange
        PetDto dto = new PetDto();
        dto.setId(11);
        dto.setName("Pip");
        dto.setOwnerId(4);
        dto.setBirthDate(LocalDate.of(2021, 7, 8));
        PetTypeDto dtoType = new PetTypeDto();
        dtoType.setId(6);
        dtoType.setName("bird");
        dto.setType(dtoType);
        VisitDto visitDto = new VisitDto();
        visitDto.setId(14);
        visitDto.setDate(LocalDate.of(2024, 2, 3));
        visitDto.setDescription("vaccination");
        dto.setVisits(List.of(visitDto));
        PetFieldsDto fields = new PetFieldsDto();
        fields.setName("Nell");
        fields.setBirthDate(LocalDate.of(2020, 5, 6));
        PetTypeDto typeDto = new PetTypeDto();
        typeDto.setId(1);
        typeDto.setName("dog");
        fields.setType(typeDto);

        // Act
        Pet petFromDto = this.mapper.toPet(dto);
        Pet petFromFields = this.mapper.toPet(fields);

        // Assert
        assertEquals(11, petFromDto.getId());
        assertEquals(4, petFromDto.getOwner().getId());
        assertEquals("Pip", petFromDto.getName());
        assertEquals(LocalDate.of(2021, 7, 8), petFromDto.getBirthDate());
        assertEquals("bird", petFromDto.getType().getName());
        assertEquals(1, petFromDto.getVisits().size());
        assertEquals("vaccination", petFromDto.getVisits().get(0).getDescription());
        assertNull(petFromFields.getId());
        assertNull(petFromFields.getOwner());
        assertEquals("Nell", petFromFields.getName());
        assertEquals(LocalDate.of(2020, 5, 6), petFromFields.getBirthDate());
        assertEquals(1, petFromFields.getType().getId());
        assertEquals(List.of(), this.mapper.toPetsDto(List.of()));
        assertEquals(List.of(), this.mapper.toPets(List.of()));
        assertEquals(List.of(), this.mapper.toPetTypeDtos(List.of()));
    }

    @Test
    void shouldPreserveNullVisitCollectionsAtMapperBoundary() {
        // Arrange
        Pet petWithNullVisits = mock(Pet.class);
        when(petWithNullVisits.getVisits()).thenReturn(null);

        // Act
        PetDto dto = this.mapper.toPetDto(petWithNullVisits);

        // Assert
        assertNull(dto.getVisits());
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapPetDtoWithNullVisitsToAnEmptyVisitCollection() {
        // Arrange
        PetDto petDto = new PetDto();
        petDto.setVisits(null);

        // Act
        Pet pet = this.mapper.toPet(petDto);

        // Assert
        assertEquals(List.of(), pet.getVisits());
    }

    @Test
    void shouldMapPetAndPetTypeCollectionsAndHandleNullInputs() {
        // Arrange
        PetDto petDto = new PetDto();
        petDto.setName("Pip");
        petDto.setOwnerId(10);
        PetType type = new PetType();
        type.setId(3);
        type.setName("rabbit");
        Pet pet = new Pet();
        pet.setName("Nell");
        pet.setType(type);

        // Act
        var pets = this.mapper.toPets(List.of(petDto));
        var petDtos = this.mapper.toPetsDto(List.of(pet));
        var typeDtos = this.mapper.toPetTypeDtos(List.of(type));
        var mappedType = this.mapper.toPetType(typeDtos.iterator().next());

        // Assert
        assertEquals(1, pets.size());
        assertEquals(10, pets.iterator().next().getOwner().getId());
        assertEquals(1, petDtos.size());
        assertEquals("Nell", petDtos.iterator().next().getName());
        assertNull(petDtos.iterator().next().getOwnerId());
        assertEquals(3, mappedType.getId());
        assertEquals("rabbit", mappedType.getName());
        assertNull(this.mapper.toPetDto(null));
        assertNull(this.mapper.toPetsDto(null));
        assertNull(this.mapper.toPets(null));
        assertNull(this.mapper.toPet((PetDto) null));
        assertNull(this.mapper.toPet((PetFieldsDto) null));
        assertNull(this.mapper.toPetTypeDto(null));
        assertNull(this.mapper.toPetType((PetTypeDto) null));
        assertNull(this.mapper.toPetTypeDtos(null));
    }
}
