package org.springframework.samples.petclinic.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "petclinic.security.enable=true",
    "spring.jpa.hibernate.ddl-auto=none",
    "spring.sql.init.mode=never"
})
@AutoConfigureMockMvc
class SecurityBehaviorTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private Roles roles;

    @Test
    void protectedEndpointRejectsMissingCredentials() throws Exception {
        mockMvc.perform(get("/api/pets"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void rolesExposeSpringSecurityRoleNames() {
        assertThat(roles.OWNER_ADMIN).isEqualTo("ROLE_OWNER_ADMIN");
        assertThat(roles.VET_ADMIN).isEqualTo("ROLE_VET_ADMIN");
        assertThat(roles.ADMIN).isEqualTo("ROLE_ADMIN");
    }
}
