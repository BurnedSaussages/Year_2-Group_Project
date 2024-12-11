package uk.ac.cf.spring.team_4_project.visitors;

import jakarta.mail.Session;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientProperties;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;
import uk.ac.cf.spring.team_4_project.site.Site;
import uk.ac.cf.spring.team_4_project.site.SiteService;
import uk.ac.cf.spring.team_4_project.staff.Staff;
import uk.ac.cf.spring.team_4_project.staff.StaffService;
import uk.ac.cf.spring.team_4_project.staff.StaffServiceImpl;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;
import uk.ac.cf.spring.team_4_project.visitorApp.ProfileTools;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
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

    @Autowired
    private StaffService staffService;

    @Autowired
    private VisitorService visitorService;

    @Autowired
    private SiteService siteService;

    @Test
    public void returnToHomeForPreVisitor() throws Exception {
        mvc
                .perform(get("/visitor-app"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                .andReturn();
    }

    @Test
    @WithMockUser(username = "user", password = "pass", roles = {"PRE_VISITOR"})
    public void returnToHomePageForVisitor() throws Exception {
        siteService.create_site(new Site("testSite"));
        VisitorDetails visitor = newVisitor();
        visitorService.addVisitor(visitor);
        Staff staff = newStaff();
        staffService.save(staff);
        System.out.println(profileTools.getProfiles(1)+"\n\n");
        profileTools.acceptProfile(1);
        OAuth2User user = new DefaultOAuth2User(
                List.of(new SimpleGrantedAuthority("ROLE_VISITOR")),
                Map.of("email_verified", true,
                        "given_name", "Test",
                        "name", "Test Vis",
                        "family_name", "Vis",
                        "email", "test@testVis.com"),
                "email" // The key for the username in the attributes map
        );
        OAuth2AuthenticationToken token = new OAuth2AuthenticationToken(user, user.getAuthorities(), "google");
        mvc
                .perform(get("/visitor-app").with(authentication(token)))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andReturn();
    }
    @Test
    @WithMockUser(username = "user", password="pass", roles = {"STAFF"})
    public void accessVisitorAppForStaff() throws Exception {
        siteService.create_site(new Site("testSite"));
        VisitorDetails visitor = newVisitor();
        visitorService.addVisitor(visitor);
        Staff staff = newStaff();
        staffService.save(staff);
        System.out.println(profileTools.getProfiles(1) + "\n\n");
        profileTools.acceptProfile(1);
        OAuth2User user = new DefaultOAuth2User(
                List.of(new SimpleGrantedAuthority("ROLE_STAFF")),
                Map.of("email_verified", true,
                        "given_name", "Test",
                        "name", "Test Staff",
                        "family_name", "Staff",
                        "email", "test@testStaff.com"),
                "email" // The key for the username in the attributes map
        );
        OAuth2AuthenticationToken token = new OAuth2AuthenticationToken(user, user.getAuthorities(), "google");
        mvc
                .perform(get("/visitor-app").with(authentication(token)))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

    }

    @Test
    public void databaseCountMatchesVisitorForms() throws Exception {
        siteService.create_site(new Site("testSite"));
        VisitorDetails visitor = newVisitor();
        visitorService.addVisitor(visitor);
        Staff staff = newStaff();
        staffService.save(staff);
        System.out.println(profileTools.getProfiles(1) + "\n\n");
        profileTools.acceptProfile(1);
        OAuth2User user = new DefaultOAuth2User(
                List.of(new SimpleGrantedAuthority("ROLE_STAFF")),
                Map.of("email_verified", true,
                        "given_name", "Test",
                        "name", "Test Staff",
                        "family_name", "Staff",
                        "email", "test@testStaff.com"),
                "email" // The key for the username in the attributes map
        );
        OAuth2AuthenticationToken token = new OAuth2AuthenticationToken(user, user.getAuthorities(), "google");
        int dbCount = profileTools.countUnauthVisitors(1);
        int formCount = getVisitorFormCount(token);
        assertEquals(dbCount, formCount);
    }

    @Test
    public void newVisitorShouldIncreaseCount() throws Exception {
        siteService.create_site(new Site("testSite"));
        VisitorDetails visitor = newVisitor();
        visitorService.addVisitor(visitor);
        Staff staff = newStaff();
        staffService.save(staff);
        System.out.println(profileTools.getProfiles(1) + "\n\n");
        profileTools.acceptProfile(1);
        OAuth2User user = new DefaultOAuth2User(
                List.of(new SimpleGrantedAuthority("ROLE_STAFF")),
                Map.of("email_verified", true,
                        "given_name", "Test",
                        "name", "Test Staff",
                        "family_name", "Staff",
                        "email", "test@testStaff.com"),
                "email" // The key for the username in the attributes map
        );
        OAuth2AuthenticationToken token = new OAuth2AuthenticationToken(user, user.getAuthorities(), "google");
        int initialCount = getVisitorFormCount(token);
        visitorService.addVisitor(newVisitor());
        int updatedCount = getVisitorFormCount(token);
        assertEquals(initialCount + 1, updatedCount);
    }

    @Test
    public void acceptVisitorShouldDecreaseCount() throws Exception {
        siteService.create_site(new Site("testSite"));
        VisitorDetails visitor = newVisitor();
        visitorService.addVisitor(visitor);
        Staff staff = newStaff();
        staffService.save(staff);
        System.out.println(profileTools.getProfiles(1) + "\n\n");
        profileTools.acceptProfile(1);
        OAuth2User user = new DefaultOAuth2User(
                List.of(new SimpleGrantedAuthority("ROLE_STAFF")),
                Map.of("email_verified", true,
                        "given_name", "Test",
                        "name", "Test Staff",
                        "family_name", "Staff",
                        "email", "test@testStaff.com"),
                "email" // The key for the username in the attributes map
        );
        OAuth2AuthenticationToken token = new OAuth2AuthenticationToken(user, user.getAuthorities(), "google");

        int initialCount = getVisitorFormCount(token);
        String lastID =profileTools.getLastID();
        mvc.perform(post("/visitor-app")
                        .with(csrf())
                        .with(authentication(token))
                        .param("action", "approve")
                        .param("id", lastID))
                .andDo(print())
                .andExpect(status().isOk());

        int updatedCount = getVisitorFormCount(token);
        assertEquals(initialCount - 1, updatedCount);
    }

    @Test
    public void declineVisitorShouldDecreaseCount() throws Exception {
        siteService.create_site(new Site("testSite"));
        VisitorDetails visitor = newVisitor();
        visitorService.addVisitor(visitor);
        Staff staff = newStaff();
        staffService.save(staff);
        System.out.println(profileTools.getProfiles(1) + "\n\n");
        profileTools.acceptProfile(1);
        OAuth2User user = new DefaultOAuth2User(
                List.of(new SimpleGrantedAuthority("ROLE_STAFF")),
                Map.of("email_verified", true,
                        "given_name", "Test",
                        "name", "Test Staff",
                        "family_name", "Staff",
                        "email", "test@testStaff.com"),
                "email" // The key for the username in the attributes map
        );
        OAuth2AuthenticationToken token = new OAuth2AuthenticationToken(user, user.getAuthorities(), "google");
        int initialCount = getVisitorFormCount(token);
        String lastID = profileTools.getLastID();
        mvc.perform(post("/visitor-app")
                        .with(csrf())
                        .with(authentication(token))
                        .param("action", "deny")
                        .param("id", lastID))
                .andDo(print())
                .andExpect(status().isOk());
        int updatedCount = getVisitorFormCount(token);
        assertEquals(initialCount - 1, updatedCount);
     }

    private int getVisitorFormCount(OAuth2AuthenticationToken token) throws Exception {
        MvcResult result = mvc
                .perform(get("/visitor-app")
                .with(authentication(token)))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String htmlContent = result.getResponse().getContentAsString();
        String formMarker = "name=\"formCount\"";

        return countOccurrences(htmlContent, formMarker);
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

    private Staff newStaff() {
        HashDetails hashDetails = new HashDetails();
        Staff staff = new Staff();
        staff.setEmail("test@testStaff.com");
        staff.setFirstname("Test");
        staff.setSurname("Staff");
        staff.setSite_id(1L);
        List<Object> token_params = new ArrayList<>();
        token_params.add("staff//");
        token_params.add(staff.getEmail());
        token_params.add("//");
        token_params.add(staff.getFirstname());
        token_params.add(staff.getSurname());
        token_params.add(staff.getSite_id());
        token_params.add("ROLE_STAFF");
        staff.setToken(hashDetails.hashList(token_params));
        return staff;
    }

    private VisitorDetails newVisitor() {
        VisitorDetails visitor = new VisitorDetails();
        visitor.setEmail("test@testVis.com");
        visitor.setFirstname("Test");
        visitor.setSurname("Vis");
        visitor.setOrganisation("Test Inc");
        visitor.setStart_time(LocalDateTime.now().plusDays(1));
        visitor.setEnd_time(LocalDateTime.now().plusDays(2));
        visitor.setSite_id(1L);
        HashDetails hashDetails = new HashDetails();
        visitor.setToken(visitorService.getHashedToken(hashDetails, visitor.getFirstname(), visitor.getSurname(), visitor.getEmail(), visitor.getOrganisation(),
                visitor.getStart_time(), visitor.getEnd_time(), visitor.getSite_id(), 1, "ROLE_VISITOR"));
        return visitor;
    }
}
