package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.util.CallMonitoringAspect;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
    classes = {PetClinicApplication.class, CallMonitoringAspectIntegrationTests.AspectTestConfiguration.class},
    properties = {
        "spring.profiles.active=h2,jdbc",
        "spring.datasource.url=jdbc:h2:mem:aspect_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "petclinic.security.enable=false"
    })
class CallMonitoringAspectIntegrationTests {

    @Autowired
    private CallMonitoringAspect aspect;

    @Autowired
    private OwnerRepository ownerRepository;

    @Test
    void shouldCountRepositoryCallsOnlyWhenMonitoringIsEnabled() {
        assertThat(aspect.isEnabled()).isTrue();
        aspect.reset();
        assertThat(aspect.getCallTime()).isZero();

        ownerRepository.findById(1);
        assertThat(aspect.getCallCount()).isPositive();
        assertThat(aspect.getCallTime()).isGreaterThanOrEqualTo(0);

        aspect.reset();
        aspect.setEnabled(false);
        assertThat(aspect.isEnabled()).isFalse();
        ownerRepository.findById(1);
        assertThat(aspect.getCallCount()).isZero();
        aspect.setEnabled(true);
        assertThat(aspect.isEnabled()).isTrue();
    }

    @Configuration(proxyBeanMethods = false)
    @EnableAspectJAutoProxy
    @Import(CallMonitoringAspect.class)
    static class AspectTestConfiguration {
    }
}
