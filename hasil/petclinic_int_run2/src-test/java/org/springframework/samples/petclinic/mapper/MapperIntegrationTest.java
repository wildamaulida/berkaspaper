package org.springframework.samples.petclinic.mapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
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
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic-mappers;DB_CLOSE_DELAY=-1")
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class MapperIntegrationTest {

    @Autowired
    private ClinicService clinicService;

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
    void shouldMapOwnersAndCollectionsInBothDirections() {
        Owner owner = clinicService.findOwnerById(3);

        OwnerDto ownerDto = ownerMapper.toOwnerDto(owner);
        assertEquals(3, ownerDto.getId());
        assertEquals("Eduardo", ownerDto.getFirstName());
        assertEquals("Rodriquez", ownerDto.getLastName());
        assertEquals("2693 Commerce St.", ownerDto.getAddress());
        assertEquals("McFarland", ownerDto.getCity());
        assertEquals("6085558763", ownerDto.getTelephone());
        assertEquals(2, ownerDto.getPets().size());
        assertEquals("Jewel", ownerDto.getPets().get(0).getName());

        Owner mappedOwner = ownerMapper.toOwner(ownerDto);
        assertEquals(ownerDto.getId(), mappedOwner.getId());
        assertEquals(ownerDto.getFirstName(), mappedOwner.getFirstName());
        assertEquals(ownerDto.getLastName(), mappedOwner.getLastName());
        assertEquals(ownerDto.getAddress(), mappedOwner.getAddress());
        assertEquals(ownerDto.getCity(), mappedOwner.getCity());
        assertEquals(ownerDto.getTelephone(), mappedOwner.getTelephone());
        assertEquals(2, mappedOwner.getPets().size());

        OwnerFieldsDto fields = new OwnerFieldsDto();
        fields.setFirstName("Updated");
        fields.setLastName("Owner");
        fields.setAddress("12 Main St");
        fields.setCity("Springfield");
        fields.setTelephone("5555555555");
        Owner fromFields = ownerMapper.toOwner(fields);
        assertNull(fromFields.getId());
        assertEquals("Updated", fromFields.getFirstName());
        assertEquals("Owner", fromFields.getLastName());
        assertEquals("12 Main St", fromFields.getAddress());
        assertEquals("Springfield", fromFields.getCity());
        assertEquals("5555555555", fromFields.getTelephone());

        List<OwnerDto> mappedDtos = ownerMapper.toOwnerDtoCollection(Arrays.asList(owner, null));
        assertEquals(2, mappedDtos.size());
        assertNull(mappedDtos.get(1));
        Collection<Owner> mappedOwners = ownerMapper.toOwners(Arrays.asList(ownerDto, null));
        assertEquals(2, mappedOwners.size());
        assertTrue(mappedOwners.stream().anyMatch(mapped -> mapped == null));

        assertNull(ownerMapper.toOwnerDto(null));
        assertNull(ownerMapper.toOwner((OwnerDto) null));
        assertNull(ownerMapper.toOwner((OwnerFieldsDto) null));
        assertNull(ownerMapper.toOwnerDtoCollection(null));
        assertNull(ownerMapper.toOwners(null));
        assertTrue(ownerMapper.toOwnerDtoCollection(List.of()).isEmpty());
        assertTrue(ownerMapper.toOwners(List.of()).isEmpty());
    }

    @Test
    void shouldMapPetsNestedOwnerAndVisitDataInBothDirections() {
        Pet pet = clinicService.findPetById(7);

        PetDto petDto = petMapper.toPetDto(pet);
        assertEquals(7, petDto.getId());
        assertEquals("Samantha", petDto.getName());
        assertEquals(LocalDate.of(2012, 9, 4), petDto.getBirthDate());
        assertEquals(6, petDto.getOwnerId());
        assertEquals(1, petDto.getType().getId());
        assertEquals("cat", petDto.getType().getName());
        assertEquals(2, petDto.getVisits().size());
        assertEquals("spayed", petDto.getVisits().get(0).getDescription());

        Pet mappedPet = petMapper.toPet(petDto);
        assertEquals(7, mappedPet.getId());
        assertEquals("Samantha", mappedPet.getName());
        assertEquals(LocalDate.of(2012, 9, 4), mappedPet.getBirthDate());
        assertEquals(6, mappedPet.getOwner().getId());
        assertEquals(petDto.getType().getId(), mappedPet.getType().getId());
        assertEquals(2, mappedPet.getVisits().size());
        assertEquals("spayed", mappedPet.getVisits().get(0).getDescription());
        assertEquals("cat", petMapper.toPetType(petDto.getType()).getName());
        assertEquals("cat", petMapper.toPetTypeDto(pet.getType()).getName());

        PetFieldsDto fields = new PetFieldsDto();
        fields.setName("New pet");
        fields.setBirthDate(LocalDate.of(2020, 1, 2));
        fields.setType(petDto.getType());
        Pet fromFields = petMapper.toPet(fields);
        assertEquals("New pet", fromFields.getName());
        assertEquals(LocalDate.of(2020, 1, 2), fromFields.getBirthDate());
        assertNull(fromFields.getId());
        assertNull(fromFields.getOwner());
        assertEquals(petDto.getType().getId(), fromFields.getType().getId());

        Pet withoutOwner = new Pet();
        withoutOwner.setName("No owner");
        PetDto noOwnerDto = petMapper.toPetDto(withoutOwner);
        assertNull(noOwnerDto.getOwnerId());

        PetDto withoutType = new PetDto();
        withoutType.setName("No type");
        Pet mappedWithoutType = petMapper.toPet(withoutType);
        assertNull(mappedWithoutType.getType());
        assertNotNull(mappedWithoutType.getOwner());
        assertNull(mappedWithoutType.getOwner().getId());

        assertNull(petMapper.toPetDto(null));
        assertNull(petMapper.toPetsDto(null));
        assertNull(petMapper.toPets(null));
        assertNull(petMapper.toPet((PetDto) null));
        assertNull(petMapper.toPet((PetFieldsDto) null));
        assertNull(petMapper.toPetTypeDto(null));
        assertNull(petMapper.toPetType(null));
        assertNull(petMapper.toPetTypeDtos(null));
        assertTrue(petMapper.toPetsDto(List.of()).isEmpty());
        assertTrue(petMapper.toPets(List.of()).isEmpty());
        assertTrue(petMapper.toPetTypeDtos(List.of()).isEmpty());
        assertEquals("cat", petMapper.toPetTypeDtos(List.of(pet.getType())).iterator().next().getName());

        List<PetDto> petDtos = petMapper.toPetsDto(Arrays.asList(pet, null)).stream().toList();
        assertEquals(2, petDtos.size());
        assertNull(petDtos.get(1));
        assertEquals(2, petMapper.toPets(Arrays.asList(petDto, null)).size());
    }

    @Test
    void shouldMapPetTypesAndEditableFields() {
        PetType petType = clinicService.findPetTypeById(6);

        PetTypeDto petTypeDto = petTypeMapper.toPetTypeDto(petType);
        assertEquals(6, petTypeDto.getId());
        assertEquals("hamster", petTypeDto.getName());
        assertEquals(6, petTypeMapper.toPetType(petTypeDto).getId());
        assertEquals("hamster", petTypeMapper.toPetType(petTypeDto).getName());

        PetTypeFieldsDto fields = petTypeMapper.toPetTypeFieldsDto(petType);
        PetType fromFields = petTypeMapper.toPetType(fields);
        assertNull(fromFields.getId());
        assertEquals("hamster", fromFields.getName());

        assertEquals(1, petTypeMapper.toPetTypeDtos(List.of(petType)).size());
        assertNull(petTypeMapper.toPetType((PetTypeDto) null));
        assertNull(petTypeMapper.toPetType((PetTypeFieldsDto) null));
        assertNull(petTypeMapper.toPetTypeDto(null));
        assertNull(petTypeMapper.toPetTypeFieldsDto(null));
        assertNull(petTypeMapper.toPetTypeDtos(null));
        assertTrue(petTypeMapper.toPetTypeDtos(List.of()).isEmpty());
    }

    @Test
    void shouldMapSpecialtiesAndCollectionsInBothDirections() {
        Specialty specialty = clinicService.findSpecialtyById(2);

        SpecialtyDto specialtyDto = specialtyMapper.toSpecialtyDto(specialty);
        assertEquals(2, specialtyDto.getId());
        assertEquals("surgery", specialtyDto.getName());
        Specialty mappedSpecialty = specialtyMapper.toSpecialty(specialtyDto);
        assertEquals(2, mappedSpecialty.getId());
        assertEquals("surgery", mappedSpecialty.getName());

        List<SpecialtyDto> specialtyDtos = specialtyMapper.toSpecialtyDtos(Arrays.asList(specialty, null))
            .stream().toList();
        assertEquals(2, specialtyDtos.size());
        assertNull(specialtyDtos.get(1));
        assertEquals(2, specialtyMapper.toSpecialtys(Arrays.asList(specialtyDto, null)).size());

        assertNull(specialtyMapper.toSpecialty(null));
        assertNull(specialtyMapper.toSpecialtyDto(null));
        assertNull(specialtyMapper.toSpecialtyDtos(null));
        assertNull(specialtyMapper.toSpecialtys(null));
        assertTrue(specialtyMapper.toSpecialtyDtos(List.of()).isEmpty());
        assertTrue(specialtyMapper.toSpecialtys(List.of()).isEmpty());
    }

    @Test
    void shouldMapUsersAndRolesWithNullAndNonNullCollections() {
        User user = new User();
        user.setUsername("mapped-user");
        user.setPassword("secret");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_OWNER_ADMIN");
        user.setRoles(java.util.Set.of(role));

        UserDto userDto = userMapper.toUserDto(user);
        assertEquals("mapped-user", userDto.getUsername());
        assertEquals(true, userDto.getEnabled());
        assertEquals("ROLE_OWNER_ADMIN", userDto.getRoles().get(0).getName());

        User mappedUser = userMapper.toUser(userDto);
        assertEquals("mapped-user", mappedUser.getUsername());
        assertEquals(true, mappedUser.getEnabled());
        assertEquals("ROLE_OWNER_ADMIN", mappedUser.getRoles().iterator().next().getName());

        RoleDto roleDto = new RoleDto();
        roleDto.setName("ROLE_VET_ADMIN");
        assertEquals("ROLE_VET_ADMIN", userMapper.toRole(userMapper.toRoleDto(userMapper.toRole(roleDto))).getName());

        assertNull(userMapper.toRole(null));
        assertNull(userMapper.toRoleDto(null));
        assertNull(userMapper.toRoleDtos(null));
        assertNull(userMapper.toUser(null));
        assertNull(userMapper.toUserDto(null));
        assertNull(userMapper.toRoles(null));
        assertTrue(userMapper.toRoleDtos(List.of()).isEmpty());
        assertTrue(userMapper.toRoles(List.of()).isEmpty());
        assertEquals("ROLE_OWNER_ADMIN", userMapper.toRoleDtos(List.of(role)).iterator().next().getName());
        Collection<Role> mappedRoles = userMapper.toRoles(Arrays.asList(roleDto, null));
        assertEquals(2, mappedRoles.size());
        assertTrue(mappedRoles.stream().anyMatch(mappedRole -> mappedRole == null));
    }

    @Test
    void shouldMapVetsAndTheirSpecialtiesFromDtoVariants() {
        Vet vet = clinicService.findVetById(3);

        VetDto vetDto = vetMapper.toVetDto(vet);
        assertEquals(3, vetDto.getId());
        assertEquals("Linda", vetDto.getFirstName());
        assertEquals("Douglas", vetDto.getLastName());
        assertEquals(2, vetDto.getSpecialties().size());
        Vet mappedVet = vetMapper.toVet(vetDto);
        assertEquals(3, mappedVet.getId());
        assertEquals("Linda", mappedVet.getFirstName());
        assertEquals("Douglas", mappedVet.getLastName());
        assertEquals(2, mappedVet.getNrOfSpecialties());

        VetFieldsDto fields = new VetFieldsDto();
        fields.setFirstName("Taylor");
        fields.setLastName("Mapper");
        fields.setSpecialties(List.of(vetDto.getSpecialties().get(0)));
        Vet fromFields = vetMapper.toVet(fields);
        assertNull(fromFields.getId());
        assertEquals("Taylor", fromFields.getFirstName());
        assertEquals("Mapper", fromFields.getLastName());
        assertEquals(1, fromFields.getNrOfSpecialties());

        assertEquals(1, vetMapper.toVetDtos(List.of(vet)).size());
        assertNull(vetMapper.toVet((VetDto) null));
        assertNull(vetMapper.toVet((VetDto) null));
        assertNull(vetMapper.toVet((VetFieldsDto) null));
        assertNull(vetMapper.toVetDto(null));
        assertNull(vetMapper.toVetDtos(null));
        assertTrue(vetMapper.toVetDtos(List.of()).isEmpty());
    }

    @Test
    void shouldMapVisitsWithAndWithoutPetReferences() {
        Visit visit = clinicService.findVisitById(1);

        VisitDto visitDto = visitMapper.toVisitDto(visit);
        assertEquals(1, visitDto.getId());
        assertEquals(LocalDate.of(2013, 1, 1), visitDto.getDate());
        assertEquals("rabies shot", visitDto.getDescription());
        assertEquals(7, visitDto.getPetId());
        Visit mappedVisit = visitMapper.toVisit(visitDto);
        assertEquals(1, mappedVisit.getId());
        assertEquals(LocalDate.of(2013, 1, 1), mappedVisit.getDate());
        assertEquals("rabies shot", mappedVisit.getDescription());
        assertEquals(7, mappedVisit.getPet().getId());

        VisitFieldsDto fields = new VisitFieldsDto();
        fields.setDate(LocalDate.of(2024, 1, 1));
        fields.setDescription("mapped visit");
        Visit fromFields = visitMapper.toVisit(fields);
        assertNull(fromFields.getId());
        assertEquals(LocalDate.of(2024, 1, 1), fromFields.getDate());
        assertNull(fromFields.getPet());
        assertEquals("mapped visit", fromFields.getDescription());

        Visit withoutPet = new Visit();
        withoutPet.setDescription("no pet");
        assertNull(visitMapper.toVisitDto(withoutPet).getPetId());

        assertNull(visitMapper.toVisit((VisitDto) null));
        assertNull(visitMapper.toVisit((VisitFieldsDto) null));
        assertNull(visitMapper.toVisitDto(null));
        assertNull(visitMapper.toVisitsDto(null));
        assertTrue(visitMapper.toVisitsDto(List.of()).isEmpty());
        assertEquals(2, visitMapper.toVisitsDto(Arrays.asList(visit, null)).size());
    }
}
