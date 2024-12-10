package uk.ac.cf.spring.team_4_project.visitors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitorApp.ProfileTools;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class VisitorAppTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ProfileTools profileTools;

    @Test
    @WithMockUser(roles = {"VISITOR"})
    public void returnToHomePageForVisitor() throws Exception {
        MvcResult result1 = mvc
                .perform(post("/visitor/request-access")
                        .with(csrf()).param("firstname", "Bob").param("surname", "Marley").param("email", "bobby@gmail.com").param("organisation", "reggae").param("token", "").param("start_time", "2025-03-03T08:30").param("end_time", "2025-03-05T18:30").param("site_id", "1"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();
        mvc
                .perform(get("/visitor-app"))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andReturn();
    }
    @Test
    @WithMockUser(username = "john", password="doe", roles = {"PRE_VISITOR"})
    public void accessVisitorAppForStaff() throws Exception {
        mvc
                .perform(get("/visitor-app"))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    public void databaseCountMatchesVisitorForms() throws Exception {
        int dbCount = profileTools.countUnauthVisitors(1);
        int formCount = getVisitorFormCount();
        assertEquals(dbCount, formCount);
    }

    @Test
    public void newVisitorShouldIncreaseCount() throws Exception {
        int initialCount = getVisitorFormCount();
        createDummyVisitor();
        int updatedCount = getVisitorFormCount();
        assertEquals(initialCount + 1, updatedCount);
    }

    @Test
    public void acceptVisitorShouldDecreaseCount() throws Exception {
        createDummyVisitor();
        int initialCount = getVisitorFormCount();
        String lastID = String.valueOf(profileTools.sqlReturnInt("SELECT visitor_id FROM visitors ORDER BY visitor_id DESC LIMIT 1"));
        mvc.perform(post("/visitor-app")
                        .with(csrf())
                        .param("action", "approve")
                        .param("id", lastID))
                .andDo(print())
                .andExpect(status().isOk());

        int updatedCount = getVisitorFormCount();
        assertEquals(initialCount - 1, updatedCount);
    }

    @Test
    public void declineVisitorShouldDecreaseCount() throws Exception {
        createDummyVisitor();
        int initialCount = getVisitorFormCount();
        int lastID = profileTools.sqlReturnInt("SELECT visitor_id FROM visitors ORDER BY visitor_id DESC LIMIT 1");
        mvc.perform(post("/visitor-app")
                        .with(csrf())
                        .param("action", "deny")
                        .param("id", String.valueOf(lastID)))
                .andDo(print())
                .andExpect(status().isOk());
        int updatedCount = getVisitorFormCount();
        assertEquals(initialCount - 1, updatedCount);
     }

    private int getVisitorFormCount() throws Exception {
        MvcResult result = mvc
                .perform(get("/visitor-app")
                .with(csrf()).param("firstname", "Bob").param("surname", "Marley").param("email", "bobby@gmail.com").param("organisation", "reggae").param("token", "").param("start_time", "2025-03-03T08:30").param("end_time", "2025-03-05T18:30").param("staff_id", "1").param("site_id", "1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();
        String formMarker = "name=\"formCount\"";

        return countOccurrences(htmlContent, formMarker);
    }

    private void createDummyVisitor() throws Exception {
        profileTools.executeSql("INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation, role) " +
                "VALUES " +
                "('Dummy', 'Visitor', 'Dummy Organisation', 'dummy@email.com', 'dummy_token_1234', '2024-11-25 09:00:00', '2024-11-25 16:00:00', 1, 0, 'visitor');");
    }

    private int countOccurrences(String content, String target) {
        int count = 0;
        int index = 0;
        while ((index = content.indexOf(target, index)) != -1) {
            count++;
            index += target.length();
        }
        return count;
    }
}
