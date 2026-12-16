package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;

import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;

import java.time.LocalDate;

public final class JpaTestData {

    private JpaTestData() {
    }

    public static Owner owner(EntityManager entityManager, String firstName, String lastName) {
        Owner owner = new Owner();
        owner.setFirstName(firstName);
        owner.setLastName(lastName);
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        entityManager.persist(owner);
        return owner;
    }

    public static PetType petType(EntityManager entityManager, String name) {
        PetType petType = new PetType();
        petType.setName(name);
        entityManager.persist(petType);
        return petType;
    }

    public static Pet pet(EntityManager entityManager, Owner owner, PetType petType, String name) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setBirthDate(LocalDate.of(2020, 1, 2));
        pet.setType(petType);
        pet.setOwner(owner);
        owner.addPet(pet);
        entityManager.persist(pet);
        return pet;
    }

    public static Visit visit(EntityManager entityManager, Pet pet, String description) {
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription(description);
        pet.addVisit(visit);
        entityManager.persist(visit);
        return visit;
    }

    public static Specialty specialty(EntityManager entityManager, String name) {
        Specialty specialty = new Specialty();
        specialty.setName(name);
        entityManager.persist(specialty);
        return specialty;
    }

    public static Vet vet(EntityManager entityManager, String firstName, String lastName, Specialty specialty) {
        Vet vet = new Vet();
        vet.setFirstName(firstName);
        vet.setLastName(lastName);
        vet.addSpecialty(specialty);
        entityManager.persist(vet);
        return vet;
    }

    public static User user(EntityManager entityManager, String username, String roleName) {
        User user = new User();
        user.setUsername(username);
        user.setPassword("encoded-password");
        user.setEnabled(true);
        Role role = new Role();
        role.setName(roleName);
        role.setUser(user);
        user.setRoles(java.util.Set.of(role));
        entityManager.persist(user);
        return user;
    }
}
