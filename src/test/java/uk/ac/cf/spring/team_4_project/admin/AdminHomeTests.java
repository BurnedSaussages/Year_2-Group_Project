package uk.ac.cf.spring.team_4_project.admin;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AdminHomeTests {

    @Autowired
    private MockMvc mvc;

    @Test
    @WithMockUser(roles={"VISITOR"})
    public void checkVisitorsCantAccessStaffPage() throws Exception {
        mvc.perform(get("/staff/homepage"))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andReturn();
    }
}
