package uk.ac.cf.spring.team_4_project.visitors;

import jakarta.validation.constraints.AssertTrue;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class VisitorRequestPermissionTests {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private VisitorRepository visitorRepository;

    @Test
    public void checkLengthVisitorsIncreasesByOne() throws Exception {
        VisitorDetails visitor = new VisitorDetails("Bob", "Marley", "boobym@gmail.com", "reggae", "", LocalDateTime.now(), LocalDateTime.now(), 1L);
        visitorRepository.addVisitor(visitor);
        assertEquals("15", visitorRepository.getCountVisitors().get(0));
    }

    @Test
    @WithMockUser(username = "bob", password="marley", roles = {"PRE_VISITOR"})
    public void getSuccessMessageWithAuthentication() throws Exception {
        MvcResult result_1 = mockMvc
                .perform(post("/visitor/request-access")
                .with(csrf()).param("firstname", "Bob").param("surname", "Marley").param("email", "bobby@gmail.com").param("organisation", "reggae").param("token", "").param("start_time", "2025-03-03T08:30").param("end_time", "2025-03-05T18:30").param("staff_id", "1").param("site_id", "1"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        MvcResult result_2 = mockMvc
                .perform(get("/visitor/visitor_waiting"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();

        MvcResult result_3 = mockMvc
                .perform(get("/"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result_3.getResponse().getContentAsString();

        assertTrue(content.contains("<a href=\"/authenticate\" class=\"button-text\">LOGIN HERE</a>"));
    }

}
