package uk.ac.cf.spring.team_4_project.security;

import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserRolesTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "STAFF")
    void staffHomePageShouldBeAccessibleByStaff() throws Exception {
        mockMvc.perform(get("/staff/homepage"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void staffHomePageShouldBeAccessibleByAdmin() throws Exception {
        mockMvc.perform(get("/staff/homepage"))
                .andExpect(status().isOk());
    }
    @Test
    @WithMockUser(roles= "WAITING_VISITOR")
    void waitingVisitorCanNotAccessRequestAccessPage() throws Exception{
        mockMvc.perform(get("/visitor/request-access"))
                .andExpect(status().isForbidden());
    }
    @Test
    @WithMockUser(roles = "WAITING_VISITOR")
    void waitingVisitorAreRedirectedToHomePage() throws Exception {
        mockMvc.perform(get("/visitor/visitor_waiting"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/")); // Verifies the redirection to the home page
    }
    //add test to test for alert when waiting visitor is sent to the homepage
    @Test
    @WithMockUser(authorities = "OIDC_USER")
    void hasAuthorityButNoRole() throws Exception {
        mockMvc.perform(get("/staff/homepage"))
                .andExpect(status().isForbidden());
    }
    @Test
    @WithMockUser(roles = "PRE_VISITOR")
    void canNotAccessVisitorHomeAsPreVisitor() throws Exception {
        mockMvc.perform(get("/visitor/home"))
                .andExpect(status().isForbidden());
    }
    @Test
    void shouldRedirectToLoginPageWithoutRoleOrAuthentication() throws Exception {
        mockMvc.perform(get("/staff/homepage"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("http://localhost/authenticate"));
    }
}
