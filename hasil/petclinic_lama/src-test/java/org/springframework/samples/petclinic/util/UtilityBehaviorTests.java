package org.springframework.samples.petclinic.util;

import java.util.List;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.Test;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.PetType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UtilityBehaviorTests {

    @Test
    void entityUtilsFindsMatchingTypeAndId() {
        PetType petType = new PetType();
        petType.setId(3);

        assertThat(EntityUtils.getById(List.of(petType), PetType.class, 3)).isSameAs(petType);
    }

    @Test
    void entityUtilsReportsMissingEntity() {
        PetType petType = new PetType();
        petType.setId(3);

        assertThatThrownBy(() -> EntityUtils.getById(List.of(petType), PetType.class, 9))
            .isInstanceOf(ObjectRetrievalFailureException.class);
    }

    @Test
    void monitoringAspectTracksEnabledCallsAndReset() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenReturn("result");

        assertThat(aspect.invoke(joinPoint)).isEqualTo("result");
        assertThat(aspect.getCallCount()).isOne();
        assertThat(aspect.getCallTime()).isGreaterThanOrEqualTo(0);
        aspect.reset();
        assertThat(aspect.getCallCount()).isZero();
        assertThat(aspect.getCallTime()).isZero();
    }

    @Test
    void monitoringAspectDoesNotCountDisabledCallsAndPropagatesFailures() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenThrow(new IllegalStateException("boom"));

        aspect.setEnabled(false);
        assertThatThrownBy(() -> aspect.invoke(joinPoint))
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("boom");
        assertThat(aspect.getCallCount()).isZero();
    }
}
