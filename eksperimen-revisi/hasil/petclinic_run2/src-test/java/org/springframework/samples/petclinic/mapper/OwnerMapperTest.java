package org.springframework.samples.petclinic.mapper;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class OwnerMapperTest {

    private final OwnerMapper mapper = configuredMapper();

    private static OwnerMapper configuredMapper() {
        OwnerMapper mapper = Mappers.getMapper(OwnerMapper.class);
        PetMapper petMapper = Mappers.getMapper(PetMapper.class);
        ReflectionTestUtils.setField(petMapper, "visitMapper", Mappers.getMapper(VisitMapper.class));
        ReflectionTestUtils.setField(mapper, "petMapper", petMapper);
        return mapper;
    }

    @Test
    void shouldMapOwnerFieldsAndItsPetsToDto() {
        // Arrange
        Owner owner = new Owner();
        owner.setId(3);
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("Analytical Engine Way");
        owner.setCity("London");
        owner.setTelephone("1234567890");
        Pet pet = new Pet();
        pet.setId(8);
        pet.setName("Milo");
        owner.addPet(pet);

        // Act
        OwnerDto dto = this.mapper.toOwnerDto(owner);

        // Assert
        assertEquals(3, dto.getId());
        assertEquals("Ada", dto.getFirstName());
        assertEquals("Lovelace", dto.getLastName());
        assertEquals("Analytical Engine Way", dto.getAddress());
        assertEquals("London", dto.getCity());
        assertEquals("1234567890", dto.getTelephone());
        assertEquals(1, dto.getPets().size());
        assertEquals("Milo", dto.getPets().get(0).getName());
        assertEquals(3, dto.getPets().get(0).getOwnerId());
    }

    @Test
    void shouldMapOwnerFieldsWithoutCreatingIdentityOrPetCollection() {
        // Arrange
        OwnerFieldsDto fields = new OwnerFieldsDto();
        fields.setFirstName("Grace");
        fields.setLastName("Hopper");
        fields.setAddress("Navy Yard");
        fields.setCity("Arlington");
        fields.setTelephone("5551234567");

        // Act
        Owner owner = this.mapper.toOwner(fields);

        // Assert
        assertNull(owner.getId());
        assertEquals("Grace", owner.getFirstName());
        assertEquals("Hopper", owner.getLastName());
        assertEquals("Navy Yard", owner.getAddress());
        assertEquals("Arlington", owner.getCity());
        assertEquals("5551234567", owner.getTelephone());
        assertEquals(List.of(), owner.getPets());
    }

    @Test
    void shouldMapPaginationMetadataAndEmptyCollections() {
        // Arrange
        var page = new PageImpl<>(List.of(new Owner()), PageRequest.of(1, 2), 5);

        // Act
        var pageDto = this.mapper.toOwnerPageDto(page);

        // Assert
        assertEquals(1, pageDto.getPage());
        assertEquals(2, pageDto.getSize());
        assertEquals(5, pageDto.getTotalElements());
        assertEquals(3, pageDto.getTotalPages());
        assertEquals(1, pageDto.getContent().size());
        assertEquals(List.of(), this.mapper.toOwnerDtoCollection(List.of()));
        assertEquals(List.of(), this.mapper.toOwners(List.of()));
    }

    @Test
    void shouldMapOwnerDtoCollectionsAndHandleNullInputs() {
        // Arrange
        OwnerDto dto = new OwnerDto();
        dto.setId(6);
        dto.setFirstName("Katherine");
        dto.setLastName("Johnson");
        dto.setAddress("1 Space Center");
        dto.setCity("Houston");
        dto.setTelephone("5559876543");
        PetDto petDto = new PetDto();
        petDto.setId(12);
        petDto.setName("Orbit");
        dto.setPets(List.of(petDto));

        // Act
        Owner owner = this.mapper.toOwner(dto);
        List<OwnerDto> ownerDtos = this.mapper.toOwnerDtoCollection(List.of(owner));
        var owners = this.mapper.toOwners(List.of(dto));

        // Assert
        assertEquals(6, owner.getId());
        assertEquals("Katherine", owner.getFirstName());
        assertEquals(1, ownerDtos.size());
        assertEquals("Johnson", ownerDtos.get(0).getLastName());
        assertEquals(1, owners.size());
        assertNull(this.mapper.toOwnerDto(null));
        assertNull(this.mapper.toOwner((OwnerDto) null));
        assertNull(this.mapper.toOwner((OwnerFieldsDto) null));
        assertNull(this.mapper.toOwnerDtoCollection(null));
        assertNull(this.mapper.toOwners(null));
        assertEquals("1 Space Center", owner.getAddress());
        assertEquals("Houston", owner.getCity());
        assertEquals("5559876543", owner.getTelephone());
        assertEquals(1, owner.getPets().size());
        assertEquals("Orbit", owner.getPets().get(0).getName());
    }

    @Test
    void shouldPreserveNullPetCollectionsAtMapperBoundary() {
        // Arrange
        Owner ownerWithoutPets = mock(Owner.class);
        when(ownerWithoutPets.getPets()).thenReturn(null);

        // Act
        OwnerDto mappedDto = this.mapper.toOwnerDto(ownerWithoutPets);

        // Assert
        assertNull(mappedDto.getPets());
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapOwnerDtoWithNullPetsToAnEmptyPetCollection() {
        // Arrange
        OwnerDto ownerDto = new OwnerDto();
        ownerDto.setPets(null);

        // Act
        Owner owner = this.mapper.toOwner(ownerDto);

        // Assert
        assertEquals(List.of(), owner.getPets());
    }
}
