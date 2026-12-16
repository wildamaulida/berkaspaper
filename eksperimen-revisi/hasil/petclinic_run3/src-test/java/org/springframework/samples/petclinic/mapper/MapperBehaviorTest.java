package org.springframework.samples.petclinic.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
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

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic_mapper;DB_CLOSE_DELAY=-1")
class MapperBehaviorTest {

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
    void shouldMapNestedOwnerPetAndVisitGraphInBothDirections() {
        Owner owner = createOwner(21, "Maya");
        PetType petType = createPetType(4, "cat");
        Pet pet = createPet(31, "Milo", owner, petType);
        pet.addVisit(createVisit(41, pet, "checkup"));
        owner.addPet(pet);

        OwnerDto ownerDto = ownerMapper.toOwnerDto(owner);

        assertThat(ownerDto.getId()).isEqualTo(21);
        assertThat(ownerDto.getFirstName()).isEqualTo("Maya");
        assertThat(ownerDto.getLastName()).isEqualTo("Mapper");
        assertThat(ownerDto.getAddress()).isEqualTo("1 Test Street");
        assertThat(ownerDto.getCity()).isEqualTo("Madison");
        assertThat(ownerDto.getTelephone()).isEqualTo("1234567890");
        assertThat(ownerDto.getPets()).singleElement().satisfies(petDto -> {
            assertThat(petDto.getId()).isEqualTo(31);
            assertThat(petDto.getOwnerId()).isEqualTo(21);
            assertThat(petDto.getType().getName()).isEqualTo("cat");
            assertThat(petDto.getVisits()).singleElement().satisfies(visitDto -> {
                assertThat(visitDto.getId()).isEqualTo(41);
                assertThat(visitDto.getDescription()).isEqualTo("checkup");
                assertThat(visitDto.getPetId()).isEqualTo(31);
            });
        });

        Owner mappedOwner = ownerMapper.toOwner(ownerDto);
        assertThat(mappedOwner.getId()).isEqualTo(21);
        assertThat(mappedOwner.getFirstName()).isEqualTo("Maya");
        assertThat(mappedOwner.getLastName()).isEqualTo("Mapper");
        assertThat(mappedOwner.getAddress()).isEqualTo("1 Test Street");
        assertThat(mappedOwner.getCity()).isEqualTo("Madison");
        assertThat(mappedOwner.getTelephone()).isEqualTo("1234567890");
        assertThat(mappedOwner.getPets()).singleElement().satisfies(mappedPet -> {
            assertThat(mappedPet.getName()).isEqualTo("Milo");
            assertThat(mappedPet.getOwner().getId()).isEqualTo(21);
            assertThat(mappedPet.getVisits()).singleElement()
                .extracting(Visit::getDescription).isEqualTo("checkup");
        });

        OwnerFieldsDto ownerFields = new OwnerFieldsDto();
        ownerFields.setFirstName("Nina");
        ownerFields.setLastName("Fields");
        ownerFields.setAddress("2 Main Street");
        ownerFields.setCity("Madison");
        ownerFields.setTelephone("1234567890");
        Owner fieldsOwner = ownerMapper.toOwner(ownerFields);
        assertThat(fieldsOwner.getId()).isNull();
        assertThat(fieldsOwner.getPets()).isEmpty();
        assertThat(fieldsOwner.getFirstName()).isEqualTo("Nina");
        assertThat(fieldsOwner.getLastName()).isEqualTo("Fields");
        assertThat(fieldsOwner.getAddress()).isEqualTo("2 Main Street");
        assertThat(fieldsOwner.getCity()).isEqualTo("Madison");
        assertThat(fieldsOwner.getTelephone()).isEqualTo("1234567890");
    }

    @Test
    void shouldMapOwnerPageMetadataAndCollections() {
        Owner owner = createOwner(5, "Page");
        var page = new PageImpl<>(List.of(owner), PageRequest.of(1, 5), 11);

        var pageDto = ownerMapper.toOwnerPageDto(page);

        assertThat(pageDto.getPage()).isEqualTo(1);
        assertThat(pageDto.getSize()).isEqualTo(5);
        assertThat(pageDto.getTotalElements()).isEqualTo(11);
        assertThat(pageDto.getTotalPages()).isEqualTo(3);
        assertThat(pageDto.getContent()).singleElement().extracting(OwnerDto::getId).isEqualTo(5);
        assertThat(ownerMapper.toOwnerDtoCollection(List.of())).isEmpty();
        assertThat(ownerMapper.toOwnerDtoCollection(null)).isNull();
        assertThat(ownerMapper.toOwners(null)).isNull();
    }

    @Test
    void shouldMapPetAndPetTypeDtosWithIgnoredFieldsAndCollections() {
        Pet pet = createPet(7, "Pip", createOwner(8, "Owner"), createPetType(9, "bird"));
        PetDto petDto = petMapper.toPetDto(pet);
        assertThat(petDto.getId()).isEqualTo(7);
        assertThat(petDto.getName()).isEqualTo("Pip");
        assertThat(petDto.getBirthDate()).isEqualTo(LocalDate.of(2020, 3, 4));
        assertThat(petDto.getOwnerId()).isEqualTo(8);
        assertThat(petDto.getType().getId()).isEqualTo(9);
        assertThat(petDto.getType().getName()).isEqualTo("bird");

        PetDto inputPetDto = new PetDto();
        inputPetDto.setId(77);
        inputPetDto.setName("Dto pet");
        inputPetDto.setBirthDate(LocalDate.of(2021, 7, 8));
        inputPetDto.setOwnerId(19);
        inputPetDto.setType(new PetTypeDto("dog", 3));
        Pet mappedPet = petMapper.toPet(inputPetDto);
        assertThat(mappedPet.getId()).isEqualTo(77);
        assertThat(mappedPet.getName()).isEqualTo("Dto pet");
        assertThat(mappedPet.getBirthDate()).isEqualTo(LocalDate.of(2021, 7, 8));
        assertThat(mappedPet.getOwner().getId()).isEqualTo(19);
        assertThat(mappedPet.getType().getId()).isEqualTo(3);
        assertThat(mappedPet.getType().getName()).isEqualTo("dog");

        PetFieldsDto petFieldsDto = new PetFieldsDto();
        petFieldsDto.setName("New pet");
        petFieldsDto.setBirthDate(LocalDate.of(2022, 5, 6));
        petFieldsDto.setType(new PetTypeDto("cat", 4));
        Pet fieldsPet = petMapper.toPet(petFieldsDto);
        assertThat(fieldsPet.getId()).isNull();
        assertThat(fieldsPet.getOwner()).isNull();
        assertThat(fieldsPet.getVisits()).isEmpty();
        assertThat(fieldsPet.getName()).isEqualTo("New pet");
        assertThat(fieldsPet.getBirthDate()).isEqualTo(LocalDate.of(2022, 5, 6));
        assertThat(fieldsPet.getType().getName()).isEqualTo("cat");

        PetTypeFieldsDto typeFieldsDto = new PetTypeFieldsDto();
        typeFieldsDto.setName("hamster");
        PetType mappedType = petTypeMapper.toPetType(typeFieldsDto);
        assertThat(mappedType.getId()).isNull();
        assertThat(mappedType.getName()).isEqualTo("hamster");

        PetTypeDto typeDto = petTypeMapper.toPetTypeDto(createPetType(3, "rabbit"));
        assertThat(typeDto.getId()).isEqualTo(3);
        PetType mappedDtoType = petTypeMapper.toPetType(typeDto);
        assertThat(mappedDtoType.getId()).isEqualTo(3);
        assertThat(mappedDtoType.getName()).isEqualTo("rabbit");
        assertThat(petTypeMapper.toPetType((PetTypeDto) null)).isNull();
        assertThat(petTypeMapper.toPetTypeDtos(List.of())).isEmpty();
        assertThat(petTypeMapper.toPetTypeDtos(null)).isNull();
        assertThat(petMapper.toPetsDto(List.of())).isEmpty();
        assertThat(petMapper.toPetsDto(null)).isNull();
        assertThat(petMapper.toPets(null)).isNull();
        assertThat(petMapper.toPetTypeDtos(null)).isNull();
    }

    @Test
    void shouldMapSpecialtyAndVetDtoCollectionsAndFields() {
        Specialty specialty = new Specialty();
        specialty.setId(2);
        specialty.setName("surgery");
        SpecialtyDto specialtyDto = specialtyMapper.toSpecialtyDto(specialty);
        assertThat(specialtyDto.getId()).isEqualTo(2);
        Specialty mappedSpecialty = specialtyMapper.toSpecialty(specialtyDto);
        assertThat(mappedSpecialty.getId()).isEqualTo(2);
        assertThat(mappedSpecialty.getName()).isEqualTo("surgery");
        assertThat(specialtyMapper.toSpecialtyDtos(List.of())).isEmpty();
        assertThat(specialtyMapper.toSpecialtyDtos(null)).isNull();
        assertThat(specialtyMapper.toSpecialtys(null)).isNull();

        Vet vet = new Vet();
        vet.setId(3);
        vet.setFirstName("Helen");
        vet.setLastName("Leary");
        vet.addSpecialty(specialty);
        VetDto vetDto = vetMapper.toVetDto(vet);
        assertThat(vetDto.getId()).isEqualTo(3);
        assertThat(vetDto.getFirstName()).isEqualTo("Helen");
        assertThat(vetDto.getLastName()).isEqualTo("Leary");
        assertThat(vetDto.getSpecialties()).singleElement().extracting(SpecialtyDto::getName).isEqualTo("surgery");
        Vet mappedVet = vetMapper.toVet(vetDto);
        assertThat(mappedVet.getId()).isEqualTo(3);
        assertThat(mappedVet.getFirstName()).isEqualTo("Helen");
        assertThat(mappedVet.getLastName()).isEqualTo("Leary");
        assertThat(mappedVet.getSpecialties()).singleElement()
            .extracting(Specialty::getName).isEqualTo("surgery");

        VetFieldsDto fieldsDto = new VetFieldsDto();
        fieldsDto.setFirstName("New");
        fieldsDto.setLastName("Vet");
        fieldsDto.setSpecialties(List.of(specialtyDto));
        Vet fieldsVet = vetMapper.toVet(fieldsDto);
        assertThat(fieldsVet.getId()).isNull();
        assertThat(fieldsVet.getFirstName()).isEqualTo("New");
        assertThat(fieldsVet.getLastName()).isEqualTo("Vet");
        assertThat(fieldsVet.getSpecialties()).extracting(Specialty::getName).containsExactly("surgery");
        assertThat(vetMapper.toVetDtos(List.of())).isEmpty();
        assertThat(vetMapper.toVetDtos(null)).isNull();
    }

    @Test
    void shouldMapUsersRolesAndVisits() {
        User user = new User();
        user.setUsername("mapper-user");
        user.setPassword("secret");
        user.setEnabled(true);
        Role role = new Role();
        role.setId(6);
        role.setName("ROLE_VET");
        role.setUser(user);
        user.setRoles(java.util.Set.of(role));

        UserDto userDto = userMapper.toUserDto(user);
        assertThat(userDto.getUsername()).isEqualTo("mapper-user");
        assertThat(userDto.getPassword()).isEqualTo("secret");
        assertThat(userDto.getRoles()).singleElement().extracting(RoleDto::getName).isEqualTo("ROLE_VET");
        User mappedUser = userMapper.toUser(userDto);
        assertThat(mappedUser.getUsername()).isEqualTo("mapper-user");
        assertThat(mappedUser.getPassword()).isEqualTo("secret");
        assertThat(mappedUser.getEnabled()).isTrue();
        assertThat(mappedUser.getRoles()).singleElement().satisfies(mappedRole -> {
            assertThat(mappedRole.getId()).isNull();
            assertThat(mappedRole.getUser()).isNull();
        });
        User disabledUser = new User();
        disabledUser.setEnabled(false);
        assertThat(userMapper.toUserDto(disabledUser).getEnabled()).isFalse();
        UserDto userWithoutRoles = new UserDto();
        userWithoutRoles.setRoles(null);
        assertThat(userMapper.toUser(userWithoutRoles).getRoles()).isNull();
        User entityWithoutRoles = new User();
        entityWithoutRoles.setRoles(null);
        assertThat(userMapper.toUserDto(entityWithoutRoles).getRoles()).isNull();
        assertThat(userMapper.toRole(new RoleDto().name("ROLE_OWNER")).getName()).isEqualTo("ROLE_OWNER");
        assertThat(userMapper.toRoleDtos(List.of())).isEmpty();
        assertThat(userMapper.toRoleDtos(null)).isNull();
        assertThat(userMapper.toRoles(null)).isNull();

        Pet pet = createPet(12, "Kit", createOwner(13, "VisitOwner"), createPetType(14, "cat"));
        Visit visit = createVisit(15, pet, "visit mapping");
        VisitDto visitDto = visitMapper.toVisitDto(visit);
        assertThat(visitDto.getId()).isEqualTo(15);
        assertThat(visitDto.getDate()).isEqualTo(LocalDate.of(2024, 4, 5));
        assertThat(visitDto.getDescription()).isEqualTo("visit mapping");
        assertThat(visitDto.getPetId()).isEqualTo(12);
        Visit mappedVisit = visitMapper.toVisit(visitDto);
        assertThat(mappedVisit.getId()).isEqualTo(15);
        assertThat(mappedVisit.getDate()).isEqualTo(LocalDate.of(2024, 4, 5));
        assertThat(mappedVisit.getDescription()).isEqualTo("visit mapping");
        assertThat(mappedVisit.getPet().getId()).isEqualTo(12);

        VisitFieldsDto fieldsDto = new VisitFieldsDto();
        fieldsDto.setDate(LocalDate.of(2024, 1, 2));
        fieldsDto.setDescription("fields visit");
        Visit fieldsVisit = visitMapper.toVisit(fieldsDto);
        assertThat(fieldsVisit.getId()).isNull();
        assertThat(fieldsVisit.getDate()).isEqualTo(LocalDate.of(2024, 1, 2));
        assertThat(fieldsVisit.getPet()).isNull();
        assertThat(fieldsVisit.getDescription()).isEqualTo("fields visit");
        assertThat(visitMapper.toVisitsDto(List.of())).isEmpty();
        assertThat(visitMapper.toVisitsDto(null)).isNull();
    }

    @Test
    void shouldReturnNullForNullSingleObjectInputs() {
        assertThat(ownerMapper.toOwnerDto(null)).isNull();
        assertThat(ownerMapper.toOwner((OwnerDto) null)).isNull();
        assertThat(ownerMapper.toOwner((OwnerFieldsDto) null)).isNull();

        assertThat(petMapper.toPetDto(null)).isNull();
        assertThat(petMapper.toPet((PetDto) null)).isNull();
        assertThat(petMapper.toPet((PetFieldsDto) null)).isNull();
        assertThat(petMapper.toPetTypeDto(null)).isNull();
        assertThat(petMapper.toPetType(null)).isNull();

        assertThat(petTypeMapper.toPetType((PetTypeDto) null)).isNull();
        assertThat(petTypeMapper.toPetType((PetTypeFieldsDto) null)).isNull();
        assertThat(petTypeMapper.toPetTypeDto(null)).isNull();
        assertThat(petTypeMapper.toPetTypeFieldsDto(null)).isNull();

        assertThat(specialtyMapper.toSpecialty(null)).isNull();
        assertThat(specialtyMapper.toSpecialtyDto(null)).isNull();
        assertThat(userMapper.toRole((RoleDto) null)).isNull();
        assertThat(userMapper.toRoleDto(null)).isNull();
        assertThat(userMapper.toUser(null)).isNull();
        assertThat(userMapper.toUserDto(null)).isNull();
        assertThat(vetMapper.toVet((VetDto) null)).isNull();
        assertThat(vetMapper.toVet((VetFieldsDto) null)).isNull();
        assertThat(vetMapper.toVetDto(null)).isNull();
        assertThat(visitMapper.toVisit((VisitDto) null)).isNull();
        assertThat(visitMapper.toVisit((VisitFieldsDto) null)).isNull();
        assertThat(visitMapper.toVisitDto(null)).isNull();
    }

    @Test
    void shouldMapNonEmptyCollectionsAndNullNestedAssociations() {
        Owner owner = createOwner(51, "Collections");
        PetType petType = createPetType(52, "cat");
        Pet pet = createPet(53, "Dot", owner, petType);
        owner.addPet(pet);

        assertThat(ownerMapper.toOwners(List.of(ownerMapper.toOwnerDto(owner))))
            .singleElement().extracting(Owner::getFirstName).isEqualTo("Collections");
        assertThat(petMapper.toPetsDto(List.of(pet))).singleElement()
            .extracting(PetDto::getOwnerId).isEqualTo(51);
        assertThat(petMapper.toPets(List.of(petMapper.toPetDto(pet)))).singleElement()
            .extracting(Pet::getName).isEqualTo("Dot");
        assertThat(petMapper.toPetTypeDtos(List.of(petType))).singleElement()
            .extracting(PetTypeDto::getName).isEqualTo("cat");
        assertThat(petTypeMapper.toPetTypeFieldsDto(petType).getName()).isEqualTo("cat");
        assertThat(petTypeMapper.toPetTypeDtos(List.of(petType))).singleElement()
            .extracting(PetTypeDto::getName).isEqualTo("cat");

        Specialty specialty = new Specialty();
        specialty.setName("dentistry");
        SpecialtyDto specialtyDto = specialtyMapper.toSpecialtyDto(specialty);
        assertThat(specialtyMapper.toSpecialtyDtos(List.of(specialty))).hasSize(1);
        assertThat(specialtyMapper.toSpecialtys(List.of(specialtyDto))).singleElement()
            .extracting(Specialty::getName).isEqualTo("dentistry");

        Role role = new Role();
        role.setName("ROLE_OWNER");
        RoleDto roleDto = userMapper.toRoleDto(role);
        assertThat(userMapper.toRoleDtos(List.of(role))).singleElement()
            .extracting(RoleDto::getName).isEqualTo("ROLE_OWNER");
        assertThat(userMapper.toRoles(List.of(roleDto))).singleElement()
            .extracting(Role::getName).isEqualTo("ROLE_OWNER");

        Vet vet = new Vet();
        vet.setFirstName("Cole");
        assertThat(vetMapper.toVetDtos(List.of(vet))).hasSize(1);

        Visit visit = createVisit(54, pet, "collection visit");
        assertThat(visitMapper.toVisitsDto(List.of(visit))).singleElement()
            .extracting(VisitDto::getPetId).isEqualTo(53);

        Pet unownedPet = createPet(55, "Alone", null, null);
        assertThat(petMapper.toPetDto(unownedPet).getOwnerId()).isNull();
        PetDto petWithoutRelations = new PetDto();
        petWithoutRelations.setOwnerId(null);
        petWithoutRelations.setType(null);
        petWithoutRelations.setVisits(List.of());
        Pet mappedPet = petMapper.toPet(petWithoutRelations);
        assertThat(mappedPet.getOwner()).isNotNull();
        assertThat(mappedPet.getOwner().getId()).isNull();
        assertThat(mappedPet.getType()).isNull();
        assertThat(mappedPet.getVisits()).isEmpty();

        VisitDto visitWithoutPet = new VisitDto();
        visitWithoutPet.setPetId(null);
        assertThat(visitMapper.toVisit(visitWithoutPet).getPet()).isNotNull();
        assertThat(visitMapper.toVisit(visitWithoutPet).getPet().getId()).isNull();
        Visit entityWithoutPet = new Visit();
        assertThat(visitMapper.toVisitDto(entityWithoutPet).getPetId()).isNull();
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapPetWhenVisitCollectionIsNull() {
        PetDto petDto = new PetDto();
        petDto.setVisits(null);

        assertThat(petMapper.toPet(petDto).getVisits()).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapOwnerWhenPetCollectionIsNull() {
        OwnerDto ownerDto = new OwnerDto();
        ownerDto.setPets(null);

        assertThat(ownerMapper.toOwner(ownerDto).getPets()).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapVetWhenSpecialtyCollectionIsNull() {
        VetDto vetDto = new VetDto();
        vetDto.setSpecialties(null);

        assertThat(vetMapper.toVet(vetDto).getSpecialties()).isEmpty();
    }

    private Owner createOwner(Integer id, String firstName) {
        Owner owner = new Owner();
        owner.setId(id);
        owner.setFirstName(firstName);
        owner.setLastName("Mapper");
        owner.setAddress("1 Test Street");
        owner.setCity("Madison");
        owner.setTelephone("1234567890");
        return owner;
    }

    private PetType createPetType(Integer id, String name) {
        PetType petType = new PetType();
        petType.setId(id);
        petType.setName(name);
        return petType;
    }

    private Pet createPet(Integer id, String name, Owner owner, PetType petType) {
        Pet pet = new Pet();
        pet.setId(id);
        pet.setName(name);
        pet.setBirthDate(LocalDate.of(2020, 3, 4));
        pet.setOwner(owner);
        pet.setType(petType);
        return pet;
    }

    private Visit createVisit(Integer id, Pet pet, String description) {
        Visit visit = new Visit();
        visit.setId(id);
        visit.setDate(LocalDate.of(2024, 4, 5));
        visit.setPet(pet);
        visit.setDescription(description);
        return visit;
    }
}
