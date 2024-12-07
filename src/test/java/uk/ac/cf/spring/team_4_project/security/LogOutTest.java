package uk.ac.cf.spring.team_4_project.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest
public class LogOutTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(username = "testUser", roles = "VISITOR") // Simulate an authenticated user
    void logoutRedirectsToHomePageAndClearsSession() throws Exception {
        mockMvc.perform(post("/logout") // Perform a POST request to the logout endpoint
                        .with(csrf())) // Include CSRF token in the request
                .andExpect(status().is3xxRedirection()) // Expect a 3xx redirection
                .andExpect(redirectedUrl("/")) // Expect redirection to the home page
                .andExpect(cookie().maxAge("JSESSIONID", 0)); // Ensure the session cookie is cleared
    }

}
