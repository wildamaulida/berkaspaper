package org.springframework.samples.petclinic.mapper;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
import org.springframework.samples.petclinic.rest.dto.RoleDto;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.UserDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.rest.dto.VetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.jpa.show-sql=false")
@ActiveProfiles({"h2", "jpa"})
class MapperTest {

    @Autowired
    private OwnerMapper ownerMapper;

    @Autowired
    private PetMapper petMapper;

    @Autowired
    private PetTypeMapper petTypeMapper;

    @Autowired
    private SpecialtyMapper specialtyMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private VetMapper vetMapper;

    @Autowired
    private VisitMapper visitMapper;

    @Test
    void shouldMapOwnerAndNestedPetFieldsInBothDirections() {
        // Arrange
        Owner owner = owner();

        // Act
        OwnerDto dto = ownerMapper.toOwnerDto(owner);
        Owner mappedOwner = ownerMapper.toOwner(dto);

        // Assert
        assertEquals(11, dto.getId());
        assertEquals("Jane", dto.getFirstName());
        assertEquals("12 Main St", dto.getAddress());
        assertEquals("London", dto.getCity());
        assertEquals("1234567890", dto.getTelephone());
        assertEquals(1, dto.getPets().size());
        assertEquals(21, dto.getPets().get(0).getId());
        assertEquals(3, dto.getPets().get(0).getType().getId());
        assertEquals("cat", dto.getPets().get(0).getType().getName());
        assertEquals(11, dto.getPets().get(0).getOwnerId());
        assertEquals(11, mappedOwner.getId());
        assertEquals("Jane", mappedOwner.getFirstName());
        assertEquals("Lovelace", mappedOwner.getLastName());
        assertEquals("12 Main St", mappedOwner.getAddress());
        assertEquals("London", mappedOwner.getCity());
        assertEquals("1234567890", mappedOwner.getTelephone());
        assertEquals("Milo", mappedOwner.getPet(21).getName());
        assertEquals(LocalDate.of(2020, 2, 3), mappedOwner.getPet(21).getBirthDate());
    }

    @Test
    void shouldMapOwnerEditableFieldsWithoutIdentityOrPets() {
        // Arrange
        OwnerFieldsDto fields = new OwnerFieldsDto("Ada", "Byron", "12 Main St", "London", "1234567890");

        // Act
        Owner owner = ownerMapper.toOwner(fields);

        // Assert
        assertTrue(owner.isNew());
        assertEquals("Ada", owner.getFirstName());
        assertEquals("Byron", owner.getLastName());
        assertEquals("12 Main St", owner.getAddress());
        assertEquals("London", owner.getCity());
        assertEquals("1234567890", owner.getTelephone());
        assertTrue(owner.getPets().isEmpty());
    }

    @Test
    void shouldMapOwnerCollectionsAndPaginationIncludingEmptyAndNullInputs() {
        // Arrange
        Owner owner = owner();

        // Act
        var emptyDtos = ownerMapper.toOwnerDtoCollection(List.of());
        var page = ownerMapper.toOwnerPageDto(new PageImpl<>(List.of(owner), PageRequest.of(1, 2), 5));

        // Assert
        assertTrue(emptyDtos.isEmpty());
        assertNull(ownerMapper.toOwnerDtoCollection(null));
        assertEquals(1, page.getPage());
        assertEquals(2, page.getSize());
        assertEquals(5, page.getTotalElements());
        assertEquals(3, page.getTotalPages());
        assertEquals("Jane", page.getContent().get(0).getFirstName());
        Collection<Owner> mappedOwners = ownerMapper.toOwners(List.of(page.getContent().get(0)));
        assertEquals(1, mappedOwners.size());
    }

    @Test
    void shouldMapPetAndOwnerIdInBothDirections() {
        // Arrange
        PetDto dto = petDto(21, 11);

        // Act
        Pet pet = petMapper.toPet(dto);
        PetDto mappedDto = petMapper.toPetDto(pet);

        // Assert
        assertEquals(21, pet.getId());
        assertEquals(11, pet.getOwner().getId());
        assertEquals("Milo", pet.getName());
        assertEquals(LocalDate.of(2020, 2, 3), pet.getBirthDate());
        assertEquals(11, mappedDto.getOwnerId());
        assertEquals("cat", mappedDto.getType().getName());
        assertNull(petMapper.toPetDto(null));
        assertTrue(petMapper.toPetsDto(List.of()).isEmpty());
        assertTrue(petMapper.toPets(List.of()).isEmpty());
    }

    @Test
    void shouldMapPetVisitsInBothDirections() {
        // Arrange
        LocalDate visitDate = LocalDate.of(2024, 5, 6);
        VisitDto visitDto = new VisitDto("checkup", 13, 21).date(visitDate);
        PetDto dto = new PetDto("Milo", LocalDate.of(2020, 2, 3), new PetTypeDto("cat", 3), 21,
            List.of(visitDto)).ownerId(11);

        // Act
        Pet pet = petMapper.toPet(dto);
        PetDto mappedDto = petMapper.toPetDto(pet);

        // Assert
        assertEquals(1, pet.getVisits().size());
        assertEquals(13, pet.getVisits().get(0).getId());
        assertEquals("checkup", pet.getVisits().get(0).getDescription());
        assertEquals(1, mappedDto.getVisits().size());
        assertEquals(13, mappedDto.getVisits().get(0).getId());
        assertEquals("checkup", mappedDto.getVisits().get(0).getDescription());
        assertEquals(visitDate, mappedDto.getVisits().get(0).getDate());
    }

    @Test
    void shouldMapPetEditableFieldsWithoutIdentityOwnerOrVisits() {
        // Arrange
        PetFieldsDto fields = new PetFieldsDto("Pip", LocalDate.of(2021, 4, 5), new PetTypeDto("bird", 4));

        // Act
        Pet pet = petMapper.toPet(fields);

        // Assert
        assertTrue(pet.isNew());
        assertNull(pet.getOwner());
        assertEquals("Pip", pet.getName());
        assertEquals("bird", pet.getType().getName());
        assertTrue(pet.getVisits().isEmpty());
    }

    @Test
    void shouldMapPetTypesAndEditableFields() {
        // Arrange
        PetTypeDto dto = new PetTypeDto("cat", 3);

        // Act
        PetType type = petTypeMapper.toPetType(dto);
        PetType mappedType = petMapper.toPetType(dto);
        PetTypeDto mappedDto = petTypeMapper.toPetTypeDto(type);
        PetTypeFieldsDto fields = petTypeMapper.toPetTypeFieldsDto(type);
        PetType fromFields = petTypeMapper.toPetType(new PetTypeFieldsDto("bird"));

        // Assert
        assertEquals(3, type.getId());
        assertEquals("cat", mappedType.getName());
        assertEquals(3, mappedType.getId());
        assertEquals(3, mappedDto.getId());
        assertEquals("cat", fields.getName());
        assertTrue(fromFields.isNew());
        assertEquals("bird", fromFields.getName());
        assertEquals(1, petTypeMapper.toPetTypeDtos(List.of(type)).size());
        assertEquals(1, petMapper.toPetTypeDtos(List.of(type)).size());
        PetTypeDto nullDto = null;
        assertNull(petTypeMapper.toPetType(nullDto));
        assertNull(petMapper.toPetType(nullDto));
    }

    @Test
    void shouldMapSpecialtiesAndHandleEmptyOrNullCollections() {
        // Arrange
        Specialty specialty = specialty(5, "dentistry");
        SpecialtyDto dto = new SpecialtyDto(5, "dentistry");

        // Act
        Specialty mapped = specialtyMapper.toSpecialty(dto);
        SpecialtyDto mappedDto = specialtyMapper.toSpecialtyDto(specialty);

        // Assert
        assertEquals(5, mapped.getId());
        assertEquals("dentistry", mapped.getName());
        assertEquals(dto, mappedDto);
        assertEquals(1, specialtyMapper.toSpecialtyDtos(List.of(specialty)).size());
        assertEquals(1, specialtyMapper.toSpecialtys(List.of(dto)).size());
        assertTrue(specialtyMapper.toSpecialtyDtos(List.of()).isEmpty());
        assertNull(specialtyMapper.toSpecialtyDtos(null));
        assertNull(specialtyMapper.toSpecialtys(null));
    }

    @Test
    void shouldMapUserAndNestedRolesInBothDirections() {
        // Arrange
        User user = new User();
        user.setUsername("jane");
        user.setPassword("secret");
        user.setEnabled(true);
        user.addRole("OWNER");

        // Act
        UserDto dto = userMapper.toUserDto(user);
        User mapped = userMapper.toUser(dto);

        // Assert
        assertEquals("jane", dto.getUsername());
        assertEquals("secret", dto.getPassword());
        assertTrue(dto.getEnabled());
        assertEquals("OWNER", dto.getRoles().get(0).getName());
        assertEquals("jane", mapped.getUsername());
        assertEquals("secret", mapped.getPassword());
        assertTrue(mapped.getEnabled());
        assertEquals("OWNER", mapped.getRoles().iterator().next().getName());
        User disabledUser = userMapper.toUser(new UserDto("inactive")
            .password("inactive-password").enabled(false));
        assertFalse(disabledUser.getEnabled());
        assertEquals("OWNER", userMapper.toRoleDto(user.getRoles().iterator().next()).getName());
        assertNull(userMapper.toRoleDto(null));
        assertFalse(userMapper.toRoleDtos(List.of()).iterator().hasNext());
        assertNull(userMapper.toRoleDtos(null));
        assertTrue(userMapper.toRoles(List.of()).isEmpty());
        assertNull(userMapper.toRoles(null));
    }

    @Test
    void shouldMapVetSpecialtiesAndIgnoreIdentityForEditableFields() {
        // Arrange
        Vet vet = new Vet();
        vet.setId(8);
        vet.setFirstName("Helen");
        vet.setLastName("Leary");
        vet.addSpecialty(specialty(5, "dentistry"));

        // Act
        VetDto dto = vetMapper.toVetDto(vet);
        Vet mappedVet = vetMapper.toVet(dto);
        Vet editableVet = vetMapper.toVet(new VetFieldsDto("Helen", "Leary",
            List.of(new SpecialtyDto(5, "dentistry"))));

        // Assert
        assertEquals(8, dto.getId());
        assertEquals("Helen", dto.getFirstName());
        assertEquals("Leary", dto.getLastName());
        assertEquals("dentistry", dto.getSpecialties().get(0).getName());
        assertEquals(8, mappedVet.getId());
        assertEquals("Helen", mappedVet.getFirstName());
        assertEquals("Leary", mappedVet.getLastName());
        assertEquals(1, mappedVet.getNrOfSpecialties());
        assertTrue(editableVet.isNew());
        assertEquals("Helen", editableVet.getFirstName());
        assertEquals("Leary", editableVet.getLastName());
        assertEquals(1, editableVet.getNrOfSpecialties());
        assertEquals(1, vetMapper.toVetDtos(List.of(vet)).size());
        assertNull(vetMapper.toVetDto(null));
        assertNull(vetMapper.toVetDtos(null));
    }

    @Test
    void shouldMapVisitsIncludingNestedPetIdAndEditableFields() {
        // Arrange
        VisitDto dto = new VisitDto("checkup", 13, 21).date(LocalDate.of(2024, 5, 6));

        // Act
        Visit visit = visitMapper.toVisit(dto);
        VisitDto mappedDto = visitMapper.toVisitDto(visit);
        Visit editableVisit = visitMapper.toVisit(new VisitFieldsDto("follow-up")
            .date(LocalDate.of(2024, 6, 7)));

        // Assert
        assertEquals(13, visit.getId());
        assertEquals(21, visit.getPet().getId());
        assertEquals("checkup", visit.getDescription());
        assertEquals(LocalDate.of(2024, 5, 6), visit.getDate());
        assertEquals(13, mappedDto.getId());
        assertEquals("checkup", mappedDto.getDescription());
        assertEquals(LocalDate.of(2024, 5, 6), mappedDto.getDate());
        assertEquals(21, mappedDto.getPetId());
        assertTrue(editableVisit.isNew());
        assertNull(editableVisit.getPet());
        assertEquals("follow-up", editableVisit.getDescription());
        assertEquals(1, visitMapper.toVisitsDto(List.of(visit)).size());
        assertTrue(visitMapper.toVisitsDto(List.of()).isEmpty());
        assertNull(visitMapper.toVisitsDto(null));
    }

    @Test
    void shouldReturnNullForNullOwnerArgumentsAndCollectionElements() {
        // Arrange and Act
        Owner nullOwner = ownerMapper.toOwner((OwnerDto) null);

        // Assert
        assertNull(ownerMapper.toOwnerDto(null));
        assertNull(nullOwner);
        assertNull(ownerMapper.toOwner((OwnerFieldsDto) null));
        assertNull(ownerMapper.toOwnerDtoCollection(null));
        assertNull(ownerMapper.toOwners(null));
        assertNull(ownerMapper.toOwnerDtoCollection(java.util.Collections.singletonList(null)).get(0));
        assertNull(ownerMapper.toOwners(java.util.Collections.singletonList(null)).iterator().next());
    }

    @Test
    void shouldReturnNullForNullPetArgumentsAndCollectionElements() {
        // Arrange
        Pet petWithoutOwner = new Pet();
        petWithoutOwner.setName("Stray");

        // Act
        PetDto dtoWithoutOwner = petMapper.toPetDto(petWithoutOwner);

        // Assert
        assertNull(petMapper.toPetDto(null));
        assertNull(petMapper.toPet((PetDto) null));
        assertNull(petMapper.toPet((PetFieldsDto) null));
        assertNull(petMapper.toPetsDto(null));
        assertNull(petMapper.toPets(null));
        assertNull(petMapper.toPetTypeDto(null));
        PetTypeDto nullPetTypeDto = null;
        assertNull(petMapper.toPetType(nullPetTypeDto));
        assertNull(petMapper.toPetTypeDtos(null));
        assertNull(petMapper.toPetsDto(java.util.Collections.singletonList(null)).iterator().next());
        assertNull(petMapper.toPets(java.util.Collections.singletonList(null)).iterator().next());
        assertNull(petMapper.toPetTypeDtos(java.util.Collections.singletonList(null)).iterator().next());
        assertNull(dtoWithoutOwner.getOwnerId());
    }

    @Test
    void shouldHandleNullPetTypeInputsAndCollectionElements() {
        // Arrange and Act
        PetTypeDto nullDto = null;
        PetTypeFieldsDto nullFields = null;

        // Assert
        assertNull(petTypeMapper.toPetType(nullDto));
        assertNull(petTypeMapper.toPetType(nullFields));
        assertNull(petTypeMapper.toPetTypeDto(null));
        assertNull(petTypeMapper.toPetTypeFieldsDto(null));
        assertNull(petTypeMapper.toPetTypeDtos(null));
        assertNull(petTypeMapper.toPetTypeDtos(java.util.Collections.singletonList(null)).get(0));
    }

    @Test
    void shouldHandleNullSpecialtiesAndCollectionElements() {
        // Arrange and Act
        SpecialtyDto nullDto = null;

        // Assert
        assertNull(specialtyMapper.toSpecialty(nullDto));
        assertNull(specialtyMapper.toSpecialtyDto(null));
        assertNull(specialtyMapper.toSpecialtyDtos(java.util.Collections.singletonList(null)).iterator().next());
        assertNull(specialtyMapper.toSpecialtys(java.util.Collections.singletonList(null)).iterator().next());
    }

    @Test
    void shouldHandleNullUsersRolesAndCollectionElements() {
        // Arrange
        UserDto userDtoWithoutRoles = new UserDto("jane").roles(null);
        User userWithoutRoles = new User();
        RoleDto roleDto = new RoleDto("OWNER");

        // Act
        User user = userMapper.toUser(userDtoWithoutRoles);
        UserDto mappedDto = userMapper.toUserDto(userWithoutRoles);

        // Assert
        assertNull(userMapper.toRole(null));
        assertNull(userMapper.toRoleDto(null));
        assertNull(userMapper.toRoleDtos(null));
        assertNull(userMapper.toRoles(null));
        assertNull(userMapper.toUser(null));
        assertNull(userMapper.toUserDto(null));
        assertNull(user.getRoles());
        assertNull(mappedDto.getRoles());
        assertNull(userMapper.toRoleDtos(java.util.Collections.singletonList(null)).iterator().next());
        assertNull(userMapper.toRoles(java.util.Collections.singletonList(null)).iterator().next());
        assertNull(userMapper.toRole(roleDto).getUser());
    }

    @Test
    void shouldReturnNullForNullVetArgumentsAndCollectionElements() {
        // Arrange and Act
        assertNull(vetMapper.toVet((VetDto) null));
        assertNull(vetMapper.toVet((VetFieldsDto) null));
        assertNull(vetMapper.toVetDto(null));
        assertNull(vetMapper.toVetDtos(null));

        // Assert
        assertNull(vetMapper.toVetDtos(java.util.Collections.singletonList(null)).iterator().next());
    }

    @Test
    void shouldHandleNullVisitsAndPets() {
        // Arrange
        Visit visitWithoutPet = new Visit();

        // Act
        VisitDto dto = visitMapper.toVisitDto(visitWithoutPet);

        // Assert
        assertNull(visitMapper.toVisit((VisitDto) null));
        assertNull(visitMapper.toVisit((VisitFieldsDto) null));
        assertNull(visitMapper.toVisitDto(null));
        assertNull(visitMapper.toVisitsDto(java.util.Collections.singletonList(null)).iterator().next());
        assertNull(dto.getPetId());
    }

    private Owner owner() {
        Owner owner = new Owner();
        owner.setId(11);
        owner.setFirstName("Jane");
        owner.setLastName("Lovelace");
        owner.setAddress("12 Main St");
        owner.setCity("London");
        owner.setTelephone("1234567890");
        Pet pet = new Pet();
        pet.setId(21);
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setType(petType(3, "cat"));
        owner.addPet(pet);
        return owner;
    }

    private PetDto petDto(int petId, int ownerId) {
        return new PetDto("Milo", LocalDate.of(2020, 2, 3), new PetTypeDto("cat", 3), petId, List.of())
            .ownerId(ownerId);
    }

    private PetType petType(int id, String name) {
        PetType type = new PetType();
        type.setId(id);
        type.setName(name);
        return type;
    }

    private Specialty specialty(int id, String name) {
        Specialty specialty = new Specialty();
        specialty.setId(id);
        specialty.setName(name);
        return specialty;
    }
}
