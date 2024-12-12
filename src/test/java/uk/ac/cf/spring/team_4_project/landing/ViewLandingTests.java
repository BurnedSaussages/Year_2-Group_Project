package uk.ac.cf.spring.team_4_project.landing;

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
public class ViewLandingTests {

    @Autowired
    private MockMvc mvc;

    @Test
    public void navbarLoadsCorrectly() throws Exception {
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
        assertTrue(content.contains("<button class=\"nav-button\" onclick=\"window.location.href = '/authenticate'\">"));
        assertTrue(content.contains("<a href=\"/authenticate\" class=\"text-link\">Log In</a>"));
        assertTrue(content.contains("<a href=\"/authenticate\" class=\"profile-link\"><img src=\"/img/profile.png\" alt=\"Profile Page Icon\"></a>"));
        assertTrue(content.contains("<a href=\"/contact\" class=\"text-link\">Get in Touch</a>"));
        assertTrue(content.contains("<a href=\"/contact\" class=\"profile-link\"><img src=\"/img/contact.png\" alt=\"Contact Us Icon\"></a>"));
  }

  @Test
  public void contentLoadsCorrectly() throws Exception{
      // Given
      MvcResult result = mvc
              .perform(get("/"))
              .andDo(print())
              .andExpect(status().isOk())
              .andReturn();

      // When
      String content = result.getResponse().getContentAsString();

      // Then
      assertTrue(content.contains("<div class=\"left\">"));
      assertTrue(content.contains("<h1 class=\"welcome-title\">WELCOME!</h1>"));
      assertTrue(content.contains("<p class=\"welcome-text\">"));
      assertTrue(content.contains("<button class=\"button-anim\" onclick=\"window.location.href = '/authenticate'\">"));
      assertTrue(content.contains("<div class=\"right\"></div>"));
  }
  @Test
  public void faviconLoadsCorrectly() throws Exception{
      // Given
      MvcResult result = mvc
              .perform(get("/"))
              .andDo(print())
              .andExpect(status().isOk())
              .andReturn();

      // When
      String content = result.getResponse().getContentAsString();

      // Then
      assertTrue(content.contains("<link rel=\"icon\" href=\"/img/wwu_icon.png\" type=\"image/x-icon\">"));
  }
}
