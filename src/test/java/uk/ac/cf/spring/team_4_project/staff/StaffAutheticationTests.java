package uk.ac.cf.spring.team_4_project.staff;


import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.staff.StaffServiceImpl;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class StaffAutheticationTests {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private StaffServiceImpl staffService;
    @Test
    @WithMockUser(roles = {"STAFF"})
    public void getSuccessMessageWithStaffAuthentication() throws Exception {

        MvcResult result = mockMvc
                .perform(get("/staff/homepage"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("<h1 class=\"welcome\">Welcome to the Staff Homepage!</h1>"));
    } //Testing that the redirect works when the staff is authenticated
    @Test
    @WithMockUser(username = "W", password="K")
    public void getForbiddenWhenAuthorityIsNotCorrect() throws Exception {
        MvcResult result = mockMvc
                .perform(get("/visitor/request-access"))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andReturn();
    }//testing the redirect works if authority is not granted
    /*
    @Test
    @WithMockUser(roles = {"STAFF"})
    public void checkUserIsStaffMember() throws Exception {
        String email = "123@example.com";
        when(staffService.checkStaff(email)).thenReturn(true);
        mockMvc.perform(get("/visitor/request-access"))
                .andExpect(status().is3xxRedirection()) // Expect redirection
                .andExpect(redirectedUrl("/staff/homepage"));
    }
    */
    //dont know how to do this test without passing in oauth demo tokens
}
