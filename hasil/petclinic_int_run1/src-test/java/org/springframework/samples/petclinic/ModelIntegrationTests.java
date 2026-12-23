package org.springframework.samples.petclinic;

import java.util.LinkedHashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.repository.VetRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:model_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "petclinic.security.enable=false"
})
class ModelIntegrationTests {

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private VetRepository vetRepository;

    @Test
    void shouldFindOwnersPetsByNameAndIdAndIgnoreUnsavedPetsWhenRequested() {
        Owner owner = ownerRepository.findById(1);
        Pet existingPet = owner.getPets().get(0);

        assertThat(owner.getPet(existingPet.getName().toUpperCase())).isSameAs(existingPet);
        assertThat(owner.getPet(existingPet.getId())).isSameAs(existingPet);
        assertThat(owner.getPet(existingPet.getName(), true)).isSameAs(existingPet);
        assertThat(owner.getPet("not a pet")).isNull();

        Pet unsavedPet = new Pet();
        unsavedPet.setName("New companion");
        owner.addPet(unsavedPet);
        assertThat(owner.getPet("new companion", false)).isSameAs(unsavedPet);
        assertThat(owner.getPet("new companion", true)).isNull();
        assertThat(owner.getPets()).isSortedAccordingTo(
            (left, right) -> String.CASE_INSENSITIVE_ORDER.compare(left.getName(), right.getName()));
        assertThatThrownBy(() -> owner.getPets().add(new Pet()))
            .isInstanceOf(UnsupportedOperationException.class);
        assertThat(owner.toString())
            .contains("lastName = 'Franklin'")
            .contains("telephone = '6085551023'");
    }

    @Test
    void shouldExposeVetSpecialtiesInNameOrder() {
        Vet vet = vetRepository.findById(2);

        assertThat(vet.getLastName()).isEqualTo("Leary");
        assertThat(vet.getSpecialties()).extracting(specialty -> specialty.getName())
            .contains("radiology");
        assertThat(vet.getSpecialties()).isSortedAccordingTo(
            (left, right) -> String.CASE_INSENSITIVE_ORDER.compare(left.getName(), right.getName()));
        assertThat(vet.getNrOfSpecialties()).isEqualTo(vet.getSpecialties().size());
    }

    @Test
    void shouldSortMultipleVetSpecialtiesByName() {
        Vet vet = new Vet();
        Specialty surgery = new Specialty();
        surgery.setName("surgery");
        Specialty radiology = new Specialty();
        radiology.setName("radiology");
        vet.addSpecialty(surgery);
        vet.addSpecialty(radiology);

        assertThat(vet.getSpecialties()).extracting(Specialty::getName)
            .containsExactly("radiology", "surgery");
    }

    @Test
    void shouldSortPetsRegardlessOfInsertionOrder() {
        Owner owner = new InsertionOrderedOwner();
        Pet later = new Pet();
        later.setName("Zulu");
        Pet earlier = new Pet();
        earlier.setName("Alpha");
        owner.addPet(later);
        owner.addPet(earlier);

        assertThat(owner.getPets()).extracting(Pet::getName).containsExactly("Alpha", "Zulu");
    }

    @Test
    void shouldAddPetAndSetItsOwnerReference() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setName("New companion");

        owner.addPet(pet);

        assertThat(owner.getPets()).containsExactly(pet);
        assertThat(pet.getOwner()).isSameAs(owner);
    }

    @Test
    void shouldFindRequestedPetIdAmongMultiplePets() {
        Owner owner = new InsertionOrderedOwner();
        Pet first = new Pet();
        first.setId(1);
        first.setName("First");
        Pet requested = new Pet();
        requested.setId(2);
        requested.setName("Requested");
        owner.addPet(first);
        owner.addPet(requested);

        assertThat(owner.getPet(2)).isSameAs(requested);
        assertThat(owner.getPet(3)).isNull();
    }

    @Test
    void shouldReturnPetsWithVisitsAndRespectEntityNewState() {
        Pet pet = petRepository.findById(7);

        assertThat(pet.getVisits()).isNotEmpty();
        assertThat(pet.getVisits().get(0).getDate()).isNotNull();
        assertThat(pet.getType().toString()).isEqualTo(pet.getType().getName());

        Pet newPet = new Pet();
        assertThat(newPet.isNew()).isTrue();
        newPet.setId(1000);
        assertThat(newPet.isNew()).isFalse();
    }

    private static class InsertionOrderedOwner extends Owner {

        private final Set<Pet> pets = new LinkedHashSet<>();

        @Override
        protected Set<Pet> getPetsInternal() {
            return pets;
        }
    }
}
