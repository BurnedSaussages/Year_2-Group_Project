package uk.ac.cf.spring.team_4_project.site;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.servlet.ModelAndView;

import static org.hibernate.validator.internal.util.Contracts.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class CreateSiteTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private SiteRepository siteRepository;

    @Mock
    private Site site;

    @Test
    @WithMockUser(roles = "ADMIN")
    public void siteIsAddedToDatabase(){
        // Given
        Site site = new Site("New Area");
        int initial_count = Integer.parseInt((String) siteRepository.check_site_count().get(0));

        // When
        siteRepository.create_site(site);
        int final_count = Integer.parseInt((String) siteRepository.check_site_count().get(0));

        // Then
        assertEquals(initial_count + 1, final_count);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void successfulRedirectWhenSiteSubmitted() throws Exception {

        // Given
        MvcResult result = mvc.perform(
                post("/staff/create-site")
                .with(csrf()).param("location_name", "New Location"))
                .andExpect(status().is3xxRedirection())
                .andReturn();

        // When
        String redirected_url = result.getResponse().getRedirectedUrl();

        // Then
        assertEquals(redirected_url, "/staff/homepage");
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void unsuccessfulRedirectWhenSiteExistsAlready() throws Exception{
        // Given
        Site site = new Site("Existing");
        siteRepository.create_site(site);

        // When
        MvcResult result = mvc.perform(
                post("/staff/create-site")
                .with(csrf()).param("location_name", "Existing"))
                .andExpect(status().isOk())
                .andReturn();

        ModelAndView modelAndView = result.getModelAndView();
        String error = (String) modelAndView.getModel().get("error");

        // Then
        assertEquals(error, "This site already exists.");
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void unsuccessfulRedirectWhenSiteEmpty() throws Exception{
        // Given
        MvcResult result = mvc.perform(
                        post("/staff/create-site")
                                .with(csrf()).param("location_name", ""))
                .andExpect(status().isOk())
                .andReturn();

        // When
        String redirected_url = result.getResponse().getRedirectedUrl();

        // Then
        assertNull(redirected_url);
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void unsuccessfulRedirectWhenSiteContainsSpecialCharacter() throws Exception{
        // Given
        MvcResult result = mvc.perform(
                        post("/staff/create-site")
                                .with(csrf()).param("location_name", "@!?"))
                .andExpect(status().isOk())
                .andReturn();

        // When
        String redirected_url = result.getResponse().getRedirectedUrl();

        // Then
        assertNull(redirected_url);
    }
}
