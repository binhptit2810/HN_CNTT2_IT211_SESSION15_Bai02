package com.attraction.session15_bai02;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.jpa.hibernate.ddl-auto=none"
})
class SecurityConfigTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(context)
            .apply(springSecurity())
            .build();
    }

    @Test
    void authEndpointsArePublic() throws Exception {
        mockMvc.perform(post("/api/auth/register"))
            .andExpect(status().isOk());

        mockMvc.perform(post("/api/auth/login"))
            .andExpect(status().isOk());
    }

    @Test
    void apiEndpointsRequireAuthentication() throws Exception {
        int statusCode = mockMvc.perform(get("/api/secure/profile"))
            .andReturn()
            .getResponse()
            .getStatus();

        assertTrue(statusCode == 401 || statusCode == 403, "Expected 401 or 403 for unauthenticated access");
    }
}
