package uk.ac.cf.spring.team_4_project;

import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jmx.export.annotation.ManagedOperation;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import uk.ac.cf.spring.team_4_project.staff.StaffService;
import uk.ac.cf.spring.team_4_project.visitor.VisitorController;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;


import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class StaffAutheticationTests {

    @Autowired
    private MockMvc mockMvc;
    @Mock
    private StaffService staffService;
    @Test
    @WithMockUser(authorities = {"OIDC_USER"})
    public void getSuccessMessageWithStaffAuthentication() throws Exception {

        MvcResult result = mockMvc
                .perform(get("/staff/homepage"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("<h1>Welcome to the Staff Homepage!</h1>"));
    }
    

}
