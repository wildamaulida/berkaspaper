package org.springframework.samples.petclinic.util;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CallMonitoringAspectTest {

    @Test
    void shouldReturnResultAndCountEnabledInvocation() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenReturn("result");

        Object result = aspect.invoke(joinPoint);

        assertEquals("result", result);
        assertEquals(1, aspect.getCallCount());
        assertTrue(aspect.getCallTime() >= 0);
        verify(joinPoint).proceed();
    }

    @Test
    void shouldCountInvocationWhenProceedThrows() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        IllegalStateException failure = new IllegalStateException("repository failure");
        when(joinPoint.toShortString()).thenReturn("repository call");
        doThrow(failure).when(joinPoint).proceed();

        IllegalStateException thrown = assertThrows(IllegalStateException.class, () -> aspect.invoke(joinPoint));

        assertSame(failure, thrown);
        assertEquals(1, aspect.getCallCount());
    }

    @Test
    void shouldDelegateWithoutCountingWhenDisabled() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        aspect.setEnabled(false);
        assertFalse(aspect.isEnabled());
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.proceed()).thenReturn("result");

        Object result = aspect.invoke(joinPoint);

        assertEquals("result", result);
        assertEquals(0, aspect.getCallCount());
        assertEquals(0, aspect.getCallTime());
        verify(joinPoint).proceed();
    }

    @Test
    void shouldResetCallMetrics() throws Throwable {
        CallMonitoringAspect aspect = new CallMonitoringAspect();
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenReturn("result");
        aspect.invoke(joinPoint);

        aspect.reset();

        assertEquals(0, aspect.getCallCount());
        assertEquals(0, aspect.getCallTime());
    }
}
