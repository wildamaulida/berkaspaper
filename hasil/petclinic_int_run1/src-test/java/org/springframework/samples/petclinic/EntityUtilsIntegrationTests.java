package org.springframework.samples.petclinic;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.util.EntityUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:entity_utils_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "petclinic.security.enable=false"
})
class EntityUtilsIntegrationTests {

    @Autowired
    private PetRepository petRepository;

    @Test
    void shouldReturnMatchingEntityAndDescribeMissingEntity() {
        Pet pet = petRepository.findById(1);

        assertThat(EntityUtils.getById(List.of(pet), Pet.class, pet.getId())).isSameAs(pet);
        assertThatThrownBy(() -> EntityUtils.getById(List.of(pet), Pet.class, 999999))
            .isInstanceOf(ObjectRetrievalFailureException.class)
            .hasMessageContaining("999999");
    }
}
