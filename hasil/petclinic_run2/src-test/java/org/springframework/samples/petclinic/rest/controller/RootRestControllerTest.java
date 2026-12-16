package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class RootRestControllerTest {

    @Test
    void shouldRedirectRootToSwaggerUi() throws Exception {
        // Arrange
        RootRestController controller = new RootRestController();
        ReflectionTestUtils.setField(controller, "servletContextPath", "/petclinic");
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        // Act and Assert
        mockMvc.perform(get("/"))
            .andExpect(status().isFound())
            .andExpect(redirectedUrl("/petclinic/swagger-ui/index.html"));
    }
}
