package uk.ac.cf.spring.team_4_project.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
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
    @WithMockUser(authorities = "OIDC_USER")
    void hasAuthorityButNoRole() throws Exception {
        mockMvc.perform(get("/staff/homepage"))
                .andExpect(status().isForbidden());
    }
    /*
    @Test
    @WithMockUser(roles = "VISITOR")
    void canAccessHomeAsApprovedVisitor() throws Exception {
        mockMvc.perform(get("/visitor/home"))
                .andExpect(status().isOk());
    }*/
    @Test
    @WithMockUser(roles = "PRE_VISITOR")
    void canNotAccessVisitorHomeAsPreVisitor() throws Exception {
        mockMvc.perform(get("/visitor/home"))
                .andExpect(status().isForbidden());
    }
}
