package org.springframework.samples.petclinic.repository.jpa;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;

@TestConfiguration
@Import({
    JpaOwnerRepositoryImpl.class,
    JpaPetRepositoryImpl.class,
    JpaPetTypeRepositoryImpl.class,
    JpaSpecialtyRepositoryImpl.class,
    JpaUserRepositoryImpl.class,
    JpaVetRepositoryImpl.class,
    JpaVisitRepositoryImpl.class
})
class JpaRepositoryTestConfiguration {
}
