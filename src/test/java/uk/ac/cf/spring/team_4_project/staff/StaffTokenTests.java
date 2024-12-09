package uk.ac.cf.spring.team_4_project.staff;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;


import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class StaffTokenTests {
    @Autowired
    private JdbcTemplate jdbc;
    @Autowired
    private MockMvc mvc;
    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void checkNewStaffHaveTokenOnceCreated() throws Exception {
        MvcResult result = mvc
                .perform(post("/newStaff")
                        .with(csrf())
                        .param("firstname", "John").param("surname", "Snow").param("email", "johnS@gmail.com").param("site_id", "1"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();
        String sql = "SELECT token FROM staff WHERE email = ?";
        List<String> raw_token = jdbc.queryForList(sql, String.class, "johnS@gmail.com");
        String db_token = raw_token.get(0);

        assertNotNull(db_token);
    }
}
