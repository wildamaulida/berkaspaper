package org.springframework.samples.petclinic.mapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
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

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:mapper-test;DB_CLOSE_DELAY=-1")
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
    private VisitMapper visitMapper;

    @Autowired
    private VetMapper vetMapper;

    @Autowired
    private SpecialtyMapper specialtyMapper;

    @Autowired
    private UserMapper userMapper;

    @Test
    void shouldMapOwnersAndPagesInBothDirections() {
        Owner owner = clinicService.findOwnerById(1);
        OwnerDto ownerDto = ownerMapper.toOwnerDto(owner);
        Owner mappedOwner = ownerMapper.toOwner(ownerDto);
        OwnerFieldsDto fields = new OwnerFieldsDto();
        fields.setFirstName("Ada");
        fields.setLastName("Mapper");
        fields.setAddress("1 Mapper Road");
        fields.setCity("Test City");
        fields.setTelephone("1234567890");

        assertThat(ownerDto.getId()).isEqualTo(owner.getId());
        assertThat(ownerDto.getPets()).isNotEmpty();
        assertThat(mappedOwner.getPets()).hasSameSizeAs(owner.getPets());
        assertThat(ownerMapper.toOwner(fields).getLastName()).isEqualTo("Mapper");
        assertThat(ownerMapper.toOwnerDtoCollection(List.of(owner))).hasSize(1);
        assertThat(ownerMapper.toOwners(List.of(ownerDto))).singleElement()
            .extracting(Owner::getLastName).isEqualTo(owner.getLastName());

        var page = clinicService.findOwners(null, PageRequest.of(0, 3));
        assertThat(ownerMapper.toOwnerPageDto(page).getTotalElements()).isEqualTo(10);
        assertThat(ownerMapper.toOwnerPageDto(page).getContent()).hasSize(3);

        assertThat(ownerMapper.toOwnerDto(null)).isNull();
        assertThat(ownerMapper.toOwner((OwnerDto) null)).isNull();
        assertThat(ownerMapper.toOwner((OwnerFieldsDto) null)).isNull();
        assertThat(ownerMapper.toOwnerDtoCollection(null)).isNull();
        assertThat(ownerMapper.toOwners(null)).isNull();
    }

    @Test
    void shouldMapPetsTypesAndNestedVisits() {
        Pet persistedPet = clinicService.findPetById(1);
        PetDto petDto = petMapper.toPetDto(persistedPet);
        Pet mappedPet = petMapper.toPet(petDto);

        VisitDto visitDto = new VisitDto();
        visitDto.setId(42);
        visitDto.setPetId(7);
        visitDto.setDate(LocalDate.of(2022, 1, 2));
        visitDto.setDescription("mapped visit");
        petDto.setVisits(List.of(visitDto));
        mappedPet = petMapper.toPet(petDto);

        PetFieldsDto petFields = new PetFieldsDto();
        petFields.setName("MapperPet");
        petFields.setBirthDate(LocalDate.of(2017, 5, 6));
        PetTypeDto petTypeDto = new PetTypeDto();
        petTypeDto.setId(1);
        petTypeDto.setName("cat");
        petFields.setType(petTypeDto);

        assertThat(petDto.getOwnerId()).isEqualTo(persistedPet.getOwner().getId());
        assertThat(mappedPet.getOwner().getId()).isEqualTo(persistedPet.getOwner().getId());
        assertThat(mappedPet.getVisits()).singleElement()
            .extracting(Visit::getDescription).isEqualTo("mapped visit");
        assertThat(petMapper.toPet(petFields).getType().getName()).isEqualTo("cat");
        assertThat(petMapper.toPetsDto(List.of(persistedPet))).hasSize(1);
        assertThat(petMapper.toPets(List.of(petDto))).hasSize(1);
        assertThat(petMapper.toPetTypeDto(persistedPet.getType()).getName()).isEqualTo("cat");
        assertThat(petMapper.toPetType(petTypeDto).getId()).isEqualTo(1);
        assertThat(petMapper.toPetTypeDtos(List.of(persistedPet.getType()))).hasSize(1);

        Pet withoutOwner = new Pet();
        assertThat(petMapper.toPetDto(withoutOwner).getOwnerId()).isNull();
        assertThat(petMapper.toPetsDto(null)).isNull();
        assertThat(petMapper.toPets(null)).isNull();
        assertThat(petMapper.toPetDto(null)).isNull();
        assertThat(petMapper.toPet((PetDto) null)).isNull();
        assertThat(petMapper.toPet((PetFieldsDto) null)).isNull();
        assertThat(petMapper.toPetTypeDto(null)).isNull();
        assertThat(petMapper.toPetType((PetTypeDto) null)).isNull();
        assertThat(petMapper.toPetTypeDtos(null)).isNull();

        PetTypeFieldsDto typeFields = new PetTypeFieldsDto();
        typeFields.setName("mapper type");
        assertThat(petTypeMapper.toPetType(typeFields).getName()).isEqualTo("mapper type");
    }

    @Test
    void shouldMapPetTypesAndVisitsWithMissingNestedEntities() {
        var petType = clinicService.findPetTypeById(1);
        PetTypeDto typeDto = petTypeMapper.toPetTypeDto(petType);
        assertThat(typeDto.getName()).isEqualTo("cat");
        assertThat(petTypeMapper.toPetType(typeDto).getId()).isEqualTo(petType.getId());
        assertThat(petTypeMapper.toPetTypeFieldsDto(petType).getName()).isEqualTo("cat");
        assertThat(petTypeMapper.toPetTypeDtos(List.of(petType))).hasSize(1);

        VisitFieldsDto visitFields = new VisitFieldsDto();
        visitFields.setDate(LocalDate.of(2022, 3, 4));
        visitFields.setDescription("fields visit");
        Visit visitFromFields = visitMapper.toVisit(visitFields);

        Visit visit = clinicService.findVisitById(1);
        VisitDto mappedVisit = visitMapper.toVisitDto(visit);
        VisitDto newVisit = new VisitDto();
        newVisit.setId(12);
        newVisit.setPetId(7);
        newVisit.setDate(LocalDate.of(2023, 4, 5));
        newVisit.setDescription("dto visit");

        assertThat(visitFromFields.getDescription()).isEqualTo("fields visit");
        assertThat(mappedVisit.getPetId()).isEqualTo(visit.getPet().getId());
        assertThat(visitMapper.toVisit(newVisit).getPet().getId()).isEqualTo(7);
        assertThat(visitMapper.toVisitsDto(List.of(visit))).hasSize(1);
        assertThat(visitMapper.toVisitDto(new Visit()).getPetId()).isNull();
        assertThat(visitMapper.toVisit((VisitDto) null)).isNull();
        assertThat(visitMapper.toVisit((VisitFieldsDto) null)).isNull();
        assertThat(visitMapper.toVisitDto(null)).isNull();
        assertThat(visitMapper.toVisitsDto(null)).isNull();
        assertThat(petTypeMapper.toPetTypeDto(null)).isNull();
        assertThat(petTypeMapper.toPetType((PetTypeDto) null)).isNull();
        assertThat(petTypeMapper.toPetType((PetTypeFieldsDto) null)).isNull();
        assertThat(petTypeMapper.toPetTypeFieldsDto(null)).isNull();
        assertThat(petTypeMapper.toPetTypeDtos(null)).isNull();
    }

    @Test
    void shouldMapVeterinariansAndSpecialtiesIncludingEmptyCollections() {
        Vet persistedVet = clinicService.findVetById(1);
        Specialty persistedSpecialty = clinicService.findSpecialtyById(1);
        Vet vetWithSpecialty = new Vet();
        vetWithSpecialty.setId(persistedVet.getId());
        vetWithSpecialty.setFirstName(persistedVet.getFirstName());
        vetWithSpecialty.setLastName(persistedVet.getLastName());
        vetWithSpecialty.setSpecialties(List.of(persistedSpecialty));
        VetDto vetDto = vetMapper.toVetDto(vetWithSpecialty);
        Vet mappedVet = vetMapper.toVet(vetDto);
        VetFieldsDto fields = new VetFieldsDto();
        fields.setFirstName("Ada");
        fields.setLastName("Mapper");
        fields.setSpecialties(List.of());
        SpecialtyDto specialtyDto = new SpecialtyDto();
        specialtyDto.setId(1);
        specialtyDto.setName("radiology");

        assertThat(vetDto.getId()).isEqualTo(persistedVet.getId());
        assertThat(mappedVet.getSpecialties()).extracting(Specialty::getName).containsExactly("radiology");
        assertThat(vetMapper.toVet(fields).getSpecialties()).isEmpty();
        assertThat(vetMapper.toVetDtos(List.of(persistedVet))).hasSize(1);
        assertThat(specialtyMapper.toSpecialty(specialtyDto).getName()).isEqualTo("radiology");
        assertThat(specialtyMapper.toSpecialtyDto(persistedSpecialty).getName()).isEqualTo("radiology");
        assertThat(specialtyMapper.toSpecialtyDtos(List.of(persistedSpecialty))).hasSize(1);
        assertThat(specialtyMapper.toSpecialtys(List.of(specialtyDto))).hasSize(1);

        assertThat(vetMapper.toVet((VetDto) null)).isNull();
        assertThat(vetMapper.toVet((VetFieldsDto) null)).isNull();
        assertThat(vetMapper.toVetDto(null)).isNull();
        assertThat(vetMapper.toVetDtos(null)).isNull();
        assertThat(specialtyMapper.toSpecialty(null)).isNull();
        assertThat(specialtyMapper.toSpecialtyDto(null)).isNull();
        assertThat(specialtyMapper.toSpecialtyDtos(null)).isNull();
        assertThat(specialtyMapper.toSpecialtys(null)).isNull();
        assertThat(vetMapper.toVetDtos(List.of())).isEmpty();
    }

    @Test
    void shouldMapUsersAndRolesWithNullAndPopulatedRoleCollections() {
        RoleDto roleDto = new RoleDto();
        roleDto.setName("ROLE_OWNER");
        UserDto userDto = new UserDto();
        userDto.setUsername("mapper-user");
        userDto.setPassword("secret");
        userDto.setEnabled(true);
        userDto.setRoles(List.of(roleDto));

        User user = userMapper.toUser(userDto);
        UserDto mappedUser = userMapper.toUserDto(user);
        Role role = userMapper.toRole(roleDto);
        Collection<Role> roles = userMapper.toRoles(List.of(roleDto));

        assertThat(user.getUsername()).isEqualTo("mapper-user");
        assertThat(user.getRoles()).extracting(Role::getName).containsExactly("ROLE_OWNER");
        assertThat(mappedUser.getRoles()).extracting(RoleDto::getName).containsExactly("ROLE_OWNER");
        assertThat(userMapper.toRoleDto(role).getName()).isEqualTo("ROLE_OWNER");
        assertThat(userMapper.toRoleDtos(user.getRoles())).hasSize(1);
        assertThat(roles).singleElement().extracting(Role::getName).isEqualTo("ROLE_OWNER");

        User noRoles = new User();
        assertThat(userMapper.toUserDto(noRoles).getRoles()).isNull();
        assertThat(userMapper.toRole(null)).isNull();
        assertThat(userMapper.toRoleDto(null)).isNull();
        assertThat(userMapper.toRoleDtos(null)).isNull();
        assertThat(userMapper.toUser((UserDto) null)).isNull();
        assertThat(userMapper.toUserDto(null)).isNull();
        assertThat(userMapper.toRoles(null)).isNull();
    }
}
