package uk.ac.cf.spring.team_4_project.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.isEmptyString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.logout;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class LogOutTest {
    @Autowired
    private MockMvc mockMvc;

    //test that when a user is logged in they get logged out
    @Test
    void testLogoutFunctionality() throws Exception {
        mockMvc.perform(post("/logout").with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(cookie().value("JSESSIONID", anyOf(emptyOrNullString()))) // check cookie is null or empty
                .andExpect(cookie().maxAge("JSESSIONID", 0));
    }
    //create mock staff user and test that they cannot access authenticated endpoints after being logged out
    @Test
    void testUserGetsLoggedOut() throws Exception {
        mockMvc.perform(get("/staff/homepage")
                        .with(user("testUser").roles("STAFF")))
                .andExpect(status().isOk());

        mockMvc.perform(post("/logout").with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(cookie().value("JSESSIONID", anyOf(emptyOrNullString())));

        mockMvc.perform(get("/staff/homepage"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/authenticate"));
    }
}
