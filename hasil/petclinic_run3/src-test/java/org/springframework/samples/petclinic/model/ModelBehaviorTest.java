package org.springframework.samples.petclinic.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ModelBehaviorTest {

    @Test
    void shouldTrackWhetherAnEntityIsNew() {
        Owner owner = new Owner();

        assertThat(owner.isNew()).isTrue();

        owner.setId(4);

        assertThat(owner.isNew()).isFalse();
    }

    @Test
    void shouldRenderNamedEntityUsingItsName() {
        PetType petType = new PetType();
        petType.setName("parrot");

        assertThat(petType.toString()).isEqualTo("parrot");
    }

    @ParameterizedTest
    @ValueSource(strings = {"SCOUT", "Scout", "scout"})
    void shouldFindPetNameWithoutCaseSensitivity(String searchName) {
        Owner owner = new Owner();
        Pet pet = newPet("Scout", 12);
        owner.addPet(pet);

        assertThat(owner.getPet(searchName)).isSameAs(pet);
    }

    @Test
    void shouldIgnoreNewPetWhenRequestedAndReturnPetsInNameOrder() {
        Owner owner = new Owner();
        Pet draft = newPet("Draft", null);
        owner.addPet(draft);

        assertThat(owner.getPet("Draft", true)).isNull();
        assertThat(owner.getPet("Draft", false)).isSameAs(draft);

        draft.setId(8);
        assertThat(owner.getPet(8)).isSameAs(draft);
        assertThat(owner.getPet(99)).isNull();
        assertThat(owner.getPet("Draft", true)).isSameAs(draft);

        Pet zebra = newPet("Zebra", 9);
        Pet alpha = newPet("alpha", 10);
        owner.addPet(zebra);
        owner.addPet(alpha);

        assertThat(owner.getPets()).extracting(Pet::getName).containsExactly("alpha", "Draft", "Zebra");
        assertThatThrownBy(() -> owner.getPets().clear()).isInstanceOf(UnsupportedOperationException.class);
        assertThat(owner.getPet("missing")).isNull();
        assertThat(owner.toString())
            .contains("lastName", "firstName", "address", "city", "telephone");
    }

    @Test
    void shouldSortPetsRegardlessOfTheirStorageIterationOrder() {
        Owner owner = new Owner();
        Pet zebra = newPet("Zebra", 9);
        Pet alpha = newPet("alpha", 10);
        owner.setPetsInternal(new LinkedHashSet<>(List.of(zebra, alpha)));

        assertThat(owner.getPets()).extracting(Pet::getName).containsExactly("alpha", "Zebra");
    }

    @Test
    void shouldAssociateVisitsAndReturnThemNewestFirst() {
        Pet pet = newPet("Milo", 3);
        Visit older = newVisit(LocalDate.of(2022, 1, 1), "annual check", 0);
        Visit newer = newVisit(LocalDate.of(2024, 6, 10), "vaccination", 1);
        pet.addVisit(older);
        pet.addVisit(newer);

        assertThat(older.getPet()).isSameAs(pet);
        assertThat(newer.getPet()).isSameAs(pet);
        assertThat(pet.getVisits()).containsExactly(newer, older);
        assertThatThrownBy(() -> pet.getVisits().clear()).isInstanceOf(UnsupportedOperationException.class);

        Pet petWithSetVisits = newPet("Nora", 4);
        petWithSetVisits.setVisits(java.util.List.of(older, newer));
        assertThat(petWithSetVisits.getVisits()).containsExactly(newer, older);
    }

    @Test
    void shouldSortCountAndClearVetSpecialties() {
        Vet vet = new Vet();
        Specialty surgery = new OrderedSpecialty(0);
        surgery.setName("Surgery");
        Specialty dentistry = new OrderedSpecialty(1);
        dentistry.setName("dentistry");
        vet.addSpecialty(surgery);
        vet.addSpecialty(dentistry);

        assertThat(vet.getNrOfSpecialties()).isEqualTo(2);
        assertThat(vet.getSpecialties()).containsExactly(dentistry, surgery);
        assertThatThrownBy(() -> vet.getSpecialties().clear()).isInstanceOf(UnsupportedOperationException.class);

        Specialty radiology = new Specialty();
        radiology.setName("radiology");
        vet.setSpecialties(java.util.List.of(radiology));
        assertThat(vet.getSpecialties()).containsExactly(radiology);

        vet.clearSpecialties();

        assertThat(vet.getNrOfSpecialties()).isZero();
        assertThat(vet.getSpecialties()).isEmpty();
    }

    @Test
    void shouldInitializeAndAddUserRoles() {
        User user = new User();

        user.addRole("ROLE_OWNER");
        user.addRole("ROLE_VET");

        assertThat(user.getRoles()).extracting(Role::getName).containsExactlyInAnyOrder("ROLE_OWNER", "ROLE_VET");
    }

    private Pet newPet(String name, Integer id) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setId(id);
        return pet;
    }

    private Visit newVisit(LocalDate date, String description) {
        Visit visit = new Visit();
        visit.setDate(date);
        visit.setDescription(description);
        return visit;
    }

    private Visit newVisit(LocalDate date, String description, int hashCode) {
        Visit visit = new OrderedVisit(hashCode);
        visit.setDate(date);
        visit.setDescription(description);
        return visit;
    }

    private static class OrderedVisit extends Visit {

        private final int hashCode;

        private OrderedVisit(int hashCode) {
            this.hashCode = hashCode;
        }

        @Override
        public int hashCode() {
            return hashCode;
        }
    }

    private static class OrderedSpecialty extends Specialty {

        private final int hashCode;

        private OrderedSpecialty(int hashCode) {
            this.hashCode = hashCode;
        }

        @Override
        public int hashCode() {
            return hashCode;
        }
    }
}
