package uk.ac.cf.spring.team_4_project.full;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import uk.ac.cf.spring.team_4_project.ProfileTools;
import uk.ac.cf.spring.team_4_project.User;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class VisitorAppTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private User user;

    @Autowired
    private ProfileTools profileTools;

    @Test
    public void returnToHomePageForVisitor() throws Exception {
        user.setRole("visitor"); //sets users role as visitor
        mvc.perform(get("/visitor-app"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/")); //should kick visitor out because they aren't meant to be there
    }

    @Test
    public void accessVisitorAppForStaff() throws Exception {
        user.setRole("staff"); //sets users role as staff
        mvc.perform(get("/visitor-app"))
                .andExpect(status().isOk()); // should allow staff role in
    }

    @Test
    public void accessVisitorAppFormanager() throws Exception {
        user.setRole("manager"); //sets users role as manager
        mvc.perform(get("/visitor-app"))
                .andExpect(status().isOk()); //should allow manager role in
    }
    @Test
    public void databaseCount() throws Exception {
        user.setRole("staff"); //sets users role as staff
        int DBcount = profileTools.countUnauthVisitors(); //runs sql query to count how many visitors should appear on page
        int count = visitorCountForm();
        assertEquals(count, DBcount); //checks database count aligns with html page count
    }
    private int visitorCountForm() throws Exception {
        String htmlResponse = mvc.perform(get("/visitor-app"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString(); //returns the html page
        String formString = "name=\"formCount\"";
        int count = 0;
        int index = 0;
        while ((index = htmlResponse.indexOf(formString, index)) != -1) {
            count++;
            index += formString.length();
        } //each form for each profile has the name "formCount" so it can be counted them using this
        return count;
    }
    @Test
    public void newVisitor() throws Exception{
        //plan
        //searches "/visitor-app" for the number of profiles (stored in "startVisitor")
        //creates two dummy visitors
        //searches "/visitor-app" again (stored in "endVisitor")
        //tests endVisitor is two more than startVisitor

        user.setRole("staff"); //sets users role as staff
        int startVisitor = visitorCountForm();
        profileTools.executeSql("INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, staff_id, site_id, authorisation, role) " +
                "VALUES " +
                "('Dummy', 'Visitor', 'Dummy Organisation', 'dummy@email.com', 'dummy_token_1234', '2024-11-25 09:00:00', '2024-11-25 16:00:00', NULL, NULL, 0, 'visitor');");
        int endVisitor = visitorCountForm();
        assertEquals(startVisitor+1, endVisitor);
    }
    @Test
    public void acceptVisitor() throws Exception{
        user.setRole("staff"); //sets users role as staff
        user.setStaffID(1);
        profileTools.executeSql("INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, staff_id, site_id, authorisation, role) " +
                "VALUES " +
                "('Dummy', 'Visitor', 'Dummy Organisation', 'dummy@email.com', 'dummy_token_1234', '2024-11-25 09:00:00', '2024-11-25 16:00:00', NULL, NULL, 0, 'visitor');");
        profileTools.executeSql("INSERT INTO staff (firstname, surname, site_id, email, role) " +
                "VALUES " +
                "('Dummy', 'Staff', 1, 'Dummy@email.com', 'staff');");
        int startVisitor = visitorCountForm();
        String lastID = String.valueOf(profileTools.sqlReturnInt("SELECT visitor_id from visitors order by visitor_id DESC LIMIT 1;", null));
        mvc.perform(MockMvcRequestBuilders.post("/visitor-app")
                        .param("action", "approve")
                        .param("id", lastID))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("html/visitorApp"));
        int endVisitor = visitorCountForm();
        assertEquals(startVisitor-1, endVisitor);
    }
    @Test
    public void declineVisitor() throws Exception{
        user.setRole("staff"); //sets users role as staff
        profileTools.executeSql("INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, staff_id, site_id, authorisation, role) " +
                "VALUES " +
                "('Dummy', 'Visitor', 'Dummy Organisation', 'dummy@email.com', 'dummy_token_1234', '2024-11-25 09:00:00', '2024-11-25 16:00:00', NULL, NULL, 0, 'visitor');");
        int startVisitor = visitorCountForm();
        String lastID = String.valueOf(profileTools.sqlReturnInt("SELECT visitor_id from visitors order by visitor_id DESC LIMIT 1;", null));
        mvc.perform(MockMvcRequestBuilders.post("/visitor-app")
                        .param("action", "deny")
                        .param("id", lastID))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("html/visitorApp"));
        int endVisitor = visitorCountForm();
        assertEquals(startVisitor-1, endVisitor);
        int foundDeleted = profileTools.sqlReturnInt("SELECT COUNT(*) FROM visitors WHERE visitor_id = ?;", lastID);
        assertEquals(foundDeleted, 0);
    }
}