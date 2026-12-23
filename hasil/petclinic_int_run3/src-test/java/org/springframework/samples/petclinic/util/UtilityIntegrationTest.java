package org.springframework.samples.petclinic.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Import;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.stereotype.Repository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:utility-test;DB_CLOSE_DELAY=-1")
@Import(UtilityIntegrationTest.MonitoringTestConfiguration.class)
class UtilityIntegrationTest {

    @TestConfiguration
    @EnableAspectJAutoProxy
    static class MonitoringTestConfiguration {

        @Bean
        CallMonitoringAspect callMonitoringAspect() {
            return new CallMonitoringAspect();
        }

        @Bean
        ProbeRepository probeRepository() {
            return new ProbeRepository();
        }
    }

    @Repository
    static class ProbeRepository {

        String read() {
            return "repository-result";
        }

        String fail() {
            throw new IllegalStateException("repository failed");
        }
    }

    @Autowired
    private CallMonitoringAspect callMonitoringAspect;

    @Autowired
    private ProbeRepository probeRepository;

    @BeforeEach
    void resetMonitoring() {
        callMonitoringAspect.reset();
        callMonitoringAspect.setEnabled(true);
    }

    @Test
    void shouldFindEntityOrThrowRetrievalFailure() {
        Pet pet = new Pet();
        pet.setId(7);

        assertThat(EntityUtils.getById(List.of(pet), Pet.class, 7)).isSameAs(pet);
        assertThatThrownBy(() -> EntityUtils.getById(List.of(pet), Pet.class, 8))
            .isInstanceOf(ObjectRetrievalFailureException.class)
            .hasMessageContaining("Pet")
            .hasMessageContaining("8");
    }

    @Test
    void shouldMeasureRepositoryInvocationsAndRespectEnabledFlag() {
        assertThat(callMonitoringAspect.getCallCount()).isZero();
        assertThat(callMonitoringAspect.getCallTime()).isZero();
        assertThat(probeRepository.read()).isEqualTo("repository-result");
        assertThat(callMonitoringAspect.getCallCount()).isEqualTo(1);
        assertThat(callMonitoringAspect.getCallTime()).isGreaterThanOrEqualTo(0);

        callMonitoringAspect.setEnabled(false);
        assertThat(probeRepository.read()).isEqualTo("repository-result");
        assertThat(callMonitoringAspect.getCallCount()).isEqualTo(1);

        callMonitoringAspect.reset();
        assertThat(callMonitoringAspect.getCallCount()).isZero();
        assertThat(callMonitoringAspect.getCallTime()).isZero();
    }

    @Test
    void shouldCountRepositoryCallsThatThrow() {
        assertThatThrownBy(() -> probeRepository.fail())
            .isInstanceOf(InvalidDataAccessApiUsageException.class)
            .hasRootCauseInstanceOf(IllegalStateException.class)
            .hasRootCauseMessage("repository failed");
        assertThat(callMonitoringAspect.getCallCount()).isEqualTo(1);
    }
}
