package uk.ac.cf.spring.team_4_project.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.logout;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest
public class LogOutTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(username = "testuser", roles = {"USER"})
    public void testLogoutRedirectsToHomepage() throws Exception {
        mockMvc.perform(logout("/logout"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/")) // Verifies that the user is redirected to "/"
                .andExpect(cookie().maxAge("JSESSIONID", 0)); // Verifies the JSESSIONID cookie is deleted
    }

    @Test
    @WithMockUser(username = "testadmin", roles = {"ADMIN"})
    public void testLogoutClearsAuthentication() throws Exception {
        mockMvc.perform(logout("/logout"))
                .andExpect(status().is3xxRedirection()) // Verify that the response is a redirect
                .andExpect(redirectedUrl("/"))         // Verify redirection to the logout success URL
                .andExpect(request().sessionAttributeDoesNotExist("SPRING_SECURITY_CONTEXT")) // Verify session is cleared
                .andExpect(cookie().value("JSESSIONID", (String) null)); // Verify JSESSIONID cookie is deleted
    }

    @Test
    public void testLogoutWithoutAuthenticatedUser() throws Exception {
        mockMvc.perform(logout("/logout"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/")); // Verifies logout still works for non-authenticated users
    }
}
