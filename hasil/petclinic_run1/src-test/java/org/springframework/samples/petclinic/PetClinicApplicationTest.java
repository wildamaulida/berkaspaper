package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;

class PetClinicApplicationTest {

    @Test
    void shouldLaunchApplicationWithProvidedArguments() {
        // Arrange
        String[] arguments = { "--spring.main.web-application-type=none" };
        ConfigurableApplicationContext context = mock(ConfigurableApplicationContext.class);

        try (var springApplication = mockStatic(SpringApplication.class)) {
            springApplication.when(() -> SpringApplication.run(PetClinicApplication.class, arguments))
                .thenReturn(context);

            // Act
            PetClinicApplication.main(arguments);

            // Assert
            springApplication.verify(() -> SpringApplication.run(PetClinicApplication.class, arguments));
        }
    }
}
