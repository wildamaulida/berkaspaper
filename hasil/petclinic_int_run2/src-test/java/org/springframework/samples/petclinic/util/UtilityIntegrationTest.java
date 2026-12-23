package org.springframework.samples.petclinic.util;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Import;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic-utilities;DB_CLOSE_DELAY=-1")
@ActiveProfiles({"h2", "jdbc"})
@Import(UtilityIntegrationTest.AspectConfiguration.class)
@Transactional
class UtilityIntegrationTest {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private CallMonitoringAspect callMonitoringAspect;

    @Autowired
    private PetRepository petRepository;

    @Test
    void shouldFindEntitiesAndReportMissingIdsFromDatabaseBackedCollections() {
        Owner owner = clinicService.findOwnerById(1);
        Collection<Pet> pets = owner.getPets();

        assertEquals(1, EntityUtils.getById(pets, Pet.class, 1).getId());
        assertThrows(ObjectRetrievalFailureException.class,
            () -> EntityUtils.getById(pets, Pet.class, 999));
        assertEquals(1, petRepository.findById(1).getId());
        assertThrows(ObjectRetrievalFailureException.class, () -> petRepository.findById(999));
    }

    @Test
    void shouldCountRepositoryCallsAndPauseWhenMonitoringIsDisabled() {
        callMonitoringAspect.reset();
        assertEquals(0, callMonitoringAspect.getCallCount());
        assertEquals(0, callMonitoringAspect.getCallTime());

        clinicService.findOwnerById(1);
        int callsWhileEnabled = callMonitoringAspect.getCallCount();
        assertTrue(callsWhileEnabled > 0);
        assertTrue(callMonitoringAspect.getCallTime() >= 0);

        callMonitoringAspect.setEnabled(false);
        assertFalse(callMonitoringAspect.isEnabled());
        clinicService.findOwnerById(2);
        assertEquals(callsWhileEnabled, callMonitoringAspect.getCallCount());

        callMonitoringAspect.setEnabled(true);
        assertTrue(callMonitoringAspect.isEnabled());
        callMonitoringAspect.reset();
        assertEquals(0, callMonitoringAspect.getCallCount());
        assertEquals(0, callMonitoringAspect.getCallTime());
    }

    @Test
    void shouldCountRepositoryCallsEvenWhenTheyThrow() {
        callMonitoringAspect.reset();

        assertThrows(EmptyResultDataAccessException.class, () -> clinicService.findVisitsByPetId(999));

        assertTrue(callMonitoringAspect.getCallCount() > 0);
    }

    @TestConfiguration
    @EnableAspectJAutoProxy
    static class AspectConfiguration {

        @Bean
        CallMonitoringAspect callMonitoringAspect() {
            return new CallMonitoringAspect();
        }
    }
}
