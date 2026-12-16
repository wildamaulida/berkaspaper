package org.springframework.samples.petclinic.repository;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.jpa.hibernate.ddl-auto=none"
})
@ActiveProfiles({"h2", "spring-data-jpa"})
@Transactional
class SpringDataRepositoryIntegrationTests {

    @Autowired
    private ClinicService clinicService;

    @Test
    void shouldReadSeededOwnersAndPetTypes() {
        List<Owner> owners = clinicService.findAllOwners().stream().toList();
        List<PetType> petTypes = clinicService.findAllPetTypes().stream().toList();

        assertThat(owners).isNotEmpty();
        assertThat(petTypes).isNotEmpty();
        assertThat(owners).allSatisfy(owner -> assertThat(owner.getLastName()).isNotBlank());
    }

    @Test
    void shouldFindOwnersByLastNamePrefixAndReturnEmptyForUnknownName() {
        assertThat(clinicService.findOwnerByLastName("Davis")).isNotEmpty();
        assertThat(clinicService.findOwnerByLastName("NoSuchOwner")).isEmpty();
    }
}
