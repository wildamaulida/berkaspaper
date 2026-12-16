package org.springframework.samples.petclinic.repository.jpa;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.model.User;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = "spring.sql.init.mode=never")
@ActiveProfiles("jpa")
@Import(JpaRepositoryTestConfiguration.class)
class JpaUserRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JpaUserRepositoryImpl repository;

    @Test
    void shouldPersistAndMergeUser() {
        // Arrange
        User user = new User();
        user.setUsername("test-user");
        user.setPassword("first-password");
        user.setEnabled(true);

        // Act
        this.repository.save(user);
        this.entityManager.flush();
        user.setPassword("updated-password");
        user.setEnabled(false);
        this.repository.save(user);
        this.entityManager.flush();
        this.entityManager.clear();

        // Assert
        User saved = this.entityManager.find(User.class, "test-user");
        assertEquals("updated-password", saved.getPassword());
        assertEquals(false, saved.getEnabled());
    }
}
