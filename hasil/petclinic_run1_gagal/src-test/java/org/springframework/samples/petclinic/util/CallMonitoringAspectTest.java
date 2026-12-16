package org.springframework.samples.petclinic.util;

import org.aspectj.lang.ProceedingJoinPoint;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CallMonitoringAspectTest {

    private final CallMonitoringAspect aspect = new CallMonitoringAspect();

    @Test
    void shouldCountSuccessfulInvocationAndReturnItsResult() throws Throwable {
        // Arrange
        assertTrue(aspect.isEnabled());
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        Object result = new Object();
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenReturn(result);

        // Act
        Object actual = aspect.invoke(joinPoint);

        // Assert
        assertSame(result, actual);
        assertEquals(1, aspect.getCallCount());
        org.junit.jupiter.api.Assertions.assertTrue(aspect.getCallTime() >= 0);
        verify(joinPoint).proceed();
    }

    @Test
    void shouldPassThroughWithoutCountingWhenDisabled() throws Throwable {
        // Arrange
        aspect.setEnabled(false);
        assertFalse(aspect.isEnabled());
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        Object result = new Object();
        when(joinPoint.proceed()).thenReturn(result);

        // Act
        Object actual = aspect.invoke(joinPoint);

        // Assert
        assertSame(result, actual);
        assertEquals(0, aspect.getCallCount());
        assertEquals(0, aspect.getCallTime());
        verify(joinPoint).proceed();
    }

    @Test
    void shouldCountInvocationEvenWhenRepositoryThrows() throws Throwable {
        // Arrange
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        IllegalStateException failure = new IllegalStateException("repository failed");
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenThrow(failure);

        // Act
        IllegalStateException actual = assertThrows(IllegalStateException.class, () -> aspect.invoke(joinPoint));

        // Assert
        assertSame(failure, actual);
        assertEquals(1, aspect.getCallCount());
        verify(joinPoint).proceed();
    }

    @Test
    void shouldResetCallCountAndAccumulatedTime() throws Throwable {
        // Arrange
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        when(joinPoint.toShortString()).thenReturn("repository call");
        when(joinPoint.proceed()).thenReturn("result");
        aspect.invoke(joinPoint);
        assertEquals(1, aspect.getCallCount());

        // Act
        aspect.reset();

        // Assert
        assertEquals(0, aspect.getCallCount());
        assertEquals(0, aspect.getCallTime());
    }
}
