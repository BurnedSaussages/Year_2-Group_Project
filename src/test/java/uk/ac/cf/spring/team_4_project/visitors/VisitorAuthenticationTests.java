package uk.ac.cf.spring.team_4_project.visitors;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class VisitorAuthenticationTests {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private VisitorService visitorService;
    @Test
    @WithMockUser(username = "bob", password="marley", authorities = {"OIDC_USER"})
    public void getSuccessMessageWithAuthentication() throws Exception {
        VisitorDetails visitor = new VisitorDetails("Bob", "Marley", "boobym@gmail.com", "reggae", "", LocalDateTime.now(), LocalDateTime.now(), 1L, 1L);
//        visitorService.addVisitor(visitor);
        MvcResult result = mockMvc
                .perform(get("/visitor/request-access"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("<h1 hidden>Success!</h1>"));
    }

    @Test
    @WithMockUser(username = "bob", password="marley")
    public void getForbiddenWhenAuthorityIsNotCorrect() throws Exception {
        MvcResult result = mockMvc
                .perform(get("/visitor/request-access"))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andReturn();
    }
    @Test
    public void getRedirectedWhenNotAuthenticated() throws Exception {
        MvcResult when = mockMvc
                .perform(get("/visitor/request-access"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        MvcResult then = mockMvc
                .perform(get("/visitor/authenticate"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = then.getResponse().getContentAsString();

        assertTrue(content.contains("<div id=\"below_welcome_visitor_auth\" class=\"child_visitor_auth\">Please authenticate with Google to continue</div>"));
    }
}
