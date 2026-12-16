package org.springframework.samples.petclinic.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.springframework.util.StopWatch;

class CallMonitoringAspectTest {

    @Test
    void shouldReturnProceedResultAndRecordSuccessfulInvocation() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenReturn("result");

        Object result = aspect.invoke(joinPoint);

        assertThat(result).isEqualTo("result");
        assertThat(aspect.getCallCount()).isEqualTo(1);
        assertThat(aspect.getCallTime()).isGreaterThanOrEqualTo(0);
        verify(joinPoint).proceed();
    }

    @Test
    void shouldRecordInvocationWhenProceedThrows() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        IllegalStateException failure = new IllegalStateException("repository failed");
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenThrow(failure);

        assertThatThrownBy(() -> aspect.invoke(joinPoint)).isSameAs(failure);
        assertThat(aspect.getCallCount()).isEqualTo(1);
    }

    @Test
    void shouldStopEachWatchAndCalculateAverageFromRecordedDurations() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenReturn("first", "second");

        try (MockedConstruction<StopWatch> stopWatches = mockConstruction(
            StopWatch.class,
            (stopWatch, context) -> when(stopWatch.getTotalTimeMillis()).thenReturn(18L))) {
            aspect.invoke(joinPoint);
            aspect.invoke(joinPoint);

            assertThat(aspect.getCallCount()).isEqualTo(2);
            assertThat(aspect.getCallTime()).isEqualTo(18L);
            assertThat(stopWatches.constructed()).hasSize(2);
            stopWatches.constructed().forEach(stopWatch -> verify(stopWatch).stop());
        }
    }

    @Test
    void shouldBypassMonitoringWhenDisabledAndResetCounters() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.proceed()).thenReturn("unmonitored");
        assertThat(aspect.isEnabled()).isTrue();
        aspect.setEnabled(false);
        assertThat(aspect.isEnabled()).isFalse();

        assertThat(aspect.invoke(joinPoint)).isEqualTo("unmonitored");
        assertThat(aspect.getCallCount()).isZero();
        assertThat(aspect.getCallTime()).isZero();
        verify(joinPoint).proceed();

        aspect.setEnabled(true);
        when(joinPoint.toShortString()).thenReturn("repository call");
        aspect.invoke(joinPoint);
        aspect.reset();
        assertThat(aspect.getCallCount()).isZero();
        assertThat(aspect.getCallTime()).isZero();
    }
}
