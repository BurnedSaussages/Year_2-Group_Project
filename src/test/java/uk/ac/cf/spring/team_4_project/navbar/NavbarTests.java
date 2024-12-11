package uk.ac.cf.spring.team_4_project.navbar;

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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class NavbarTests {

    @Autowired
    private MockMvc mvc;

    @Test
    @WithMockUser(roles = {"VISITOR"})
    public void visitorNavbarLoadsCorrectly() throws Exception{
        // Given
        MvcResult result = mvc
                .perform(get("/"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // When
        String content = result.getResponse().getContentAsString();
        System.out.println(content);

        // Then
        assertTrue(content.contains("<a href=\"/\" class=\"home-link\">"));
        assertTrue(content.contains("<img src=\"/img/wwu_logo.png\" class=\"home-link\" alt=\"Wales and Western Utilities Logo\">"));
        assertTrue(content.contains("<button class=\"nav-button\" onclick=\"window.location.href = '/visitor/home'\">"));
        assertTrue(content.contains("<a href=\"/visitor/home\" class=\"text-link\">Profile</a>"));
        assertTrue(content.contains("<a href=\"/visitor/home\" class=\"profile-link\"><img src=\"/img/profile.png\" alt=\"Profile Page Icon\"></a>"));
        assertTrue(content.contains("<a href=\"/logout\" class=\"text-link\">Log Out</a>"));
        assertTrue(content.contains("<a href=\"/logout\" class=\"profile-link\"><img src=\"/img/exit.png\" alt=\"Logout Icon\"></a>"));
    }

    @Test
    @WithMockUser(roles={"STAFF"})
    public void testNavbarShowsCorrectButtonForStaff() throws Exception{
        MvcResult result = mvc
                .perform(get("/staff/homepage"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String response = result.getResponse().getContentAsString();
        assertTrue(response.contains("<button class=\"nav-button\" onclick=\"window.location.href = '/staff/homepage'\">"));
        assertTrue(response.contains("<a href=\"/contact\" class=\"text-link\">Get in Touch</a>"));
        assertTrue(response.contains("<a href=\"/contact\" class=\"profile-link\"><img src=\"/img/contact.png\" alt=\"Contact Us Icon\"></a>"));
    }

    @Test
    @WithMockUser(roles={"ADMIN"})
    public void testNavbarShowsCorrectButtonForAdmin() throws Exception{
        MvcResult result = mvc
                .perform(get("/staff/homepage"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String response = result.getResponse().getContentAsString();
        assertTrue(response.contains("class=\"text-link\">Admin Pages</a>"));
    }
}
