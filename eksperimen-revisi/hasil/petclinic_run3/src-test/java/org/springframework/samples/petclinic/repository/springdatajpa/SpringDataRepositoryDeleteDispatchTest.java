package org.springframework.samples.petclinic.repository.springdatajpa;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.test.util.ReflectionTestUtils;

class SpringDataRepositoryDeleteDispatchTest {

    @Test
    void shouldDelegateManagedPetDeleteOperationsToEntityManager() {
        EntityManager entityManager = mock(EntityManager.class);
        Query deleteQuery = mock(Query.class);
        Pet pet = new Pet();
        pet.setId(42);
        when(entityManager.createQuery("DELETE FROM Visit visit WHERE pet.id=42")).thenReturn(deleteQuery);
        when(entityManager.createQuery("DELETE FROM Pet pet WHERE id=42")).thenReturn(deleteQuery);
        when(entityManager.contains(pet)).thenReturn(true);
        when(deleteQuery.executeUpdate()).thenReturn(1);
        SpringDataPetRepositoryImpl repository = new SpringDataPetRepositoryImpl();
        ReflectionTestUtils.setField(repository, "em", entityManager);

        repository.delete(pet);

        verify(deleteQuery, times(2)).executeUpdate();
        verify(entityManager).contains(pet);
        verify(entityManager).remove(pet);
    }

    @Test
    void shouldDelegateManagedVisitDeleteOperationToEntityManager() {
        EntityManager entityManager = mock(EntityManager.class);
        Query deleteQuery = mock(Query.class);
        Visit visit = new Visit();
        visit.setId(24);
        when(entityManager.createQuery("DELETE FROM Visit visit WHERE id=24")).thenReturn(deleteQuery);
        when(entityManager.contains(visit)).thenReturn(true);
        when(deleteQuery.executeUpdate()).thenReturn(1);
        SpringDataVisitRepositoryImpl repository = new SpringDataVisitRepositoryImpl();
        ReflectionTestUtils.setField(repository, "em", entityManager);

        repository.delete(visit);

        verify(deleteQuery).executeUpdate();
        verify(entityManager).contains(visit);
        verify(entityManager).remove(visit);
    }
}
