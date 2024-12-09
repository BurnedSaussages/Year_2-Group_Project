package uk.ac.cf.spring.team_4_project.security;

import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.staff.StaffServiceImpl;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserRolesTest {
    @Autowired
    private MockMvc mockMvc;
    /*
    @Autowired
    private StaffServiceImpl staffService;

    @Autowired
    private VisitorService visitorService;

    @Mock
    private OAuth2AuthenticationToken mockAuth;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }*/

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
    /*
    @Test
    @WithMockUser(authorities = "OIDC_USER")
    void shouldRedirectToStaffHomepageWhenRoleIsStaff() throws Exception {
        // Mock the behavior of the staffService
        when(staffService.checkStaff("staff@example.com")).thenReturn(true);
        when(staffService.isAdmin("staff@example.com")).thenReturn(false);

        OAuth2AuthenticationToken authentication = createMockOAuth2Authentication("staff@example.com");

        mockMvc.perform(get("/visitor_staff_redirect").with(authentication(authentication)))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/staff/homepage"));

        verify(staffService).checkStaff("staff@example.com");
        verify(staffService).isAdmin("staff@example.com");
    }

    @Test
    void shouldRedirectToVisitorHomeWhenRoleIsVisitor() throws Exception {
        // Mock the behavior of the visitorService
        when(visitorService.CheckEmail("visitor@example.com")).thenReturn(true);
        when(visitorService.getVisitorAuthorisation("visitor@example.com")).thenReturn(Collections.singletonList(1));

        OAuth2AuthenticationToken authentication = createMockOAuth2Authentication("visitor@example.com");

        mockMvc.perform(get("/visitor_staff_redirect").with(authentication(authentication)))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/visitor/home"));

        verify(visitorService).CheckEmail("visitor@example.com");
        verify(visitorService).getVisitorAuthorisation("visitor@example.com");
    }

    @Test
    void shouldRedirectToPreVisitorWhenEmailIsUnknown() throws Exception {
        // Simulate an email not found in either service
        when(staffService.checkStaff("unknown@example.com")).thenReturn(false);
        when(visitorService.CheckEmail("unknown@example.com")).thenReturn(false);

        OAuth2AuthenticationToken authentication = createMockOAuth2Authentication("unknown@example.com");

        mockMvc.perform(get("/visitor_staff_redirect").with(authentication(authentication)))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/visitor/request-access"));

        verify(staffService).checkStaff("unknown@example.com");
        verify(visitorService).CheckEmail("unknown@example.com");
    }*/
}
