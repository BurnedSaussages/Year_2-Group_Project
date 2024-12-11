package uk.ac.cf.spring.team_4_project.staff;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class StaffHomeTest {

    @Autowired
    private MockMvc mvc;
    @Test
    @WithMockUser(roles={"VISITOR"})
    public void checkVisitorsCantAccessStaffPage() throws Exception {
        mvc.perform(get("/admin/home"))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andReturn();
    }
}
