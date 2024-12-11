package uk.ac.cf.spring.team_4_project.site;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class EditSiteTest {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private SiteRepository siteRepository;
    @Test
    @WithMockUser(roles = "ADMIN")
    public void editSiteName() throws Exception {
        //create new site with name old location
        Site testSite = new Site();
        testSite.setLocation_name("Old Location");
        siteRepository.create_site(testSite);

        String newLocation = "New Location";
        //call the edit site location
        MvcResult result = mvc.perform(
                        post("/staff/edit-site/{locationName}","Old Location")
                                .param("newLocationName", newLocation)
                                .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andReturn();

        //check that the site has been updated with the new name
        Site site = siteRepository.getSite(newLocation);
        assertNotEquals(site.getLocation_name(), "Old Location");
        assertEquals(site.getLocation_name(),newLocation);
    }
    @Test
    @WithMockUser(roles = "ADMIN")
    public void onlyAllowValidLocationName() throws Exception {
        // creates a dummy site
        Site testSite = new Site();
        testSite.setLocation_name("Old Location");
        siteRepository.create_site(testSite);
        //calls the edite site mapping and tries to update with a name that contains characters
        MvcResult result = mvc.perform(
                        post("/staff/edit-site/{locationName}", "Old Location")
                                .param("newLocationName", "@@//") //uses an invalid name
                                .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(view().name("site/update_site"))
                .andExpect(model().attributeExists("errorMessage"))
                .andExpect(model().attribute("errorMessage", "No special characters allowed"))
                .andReturn();
        //checks to see if the in valid location has been added to the db
        boolean oldSiteExists = siteRepository.site_exists("Old Location");
        boolean invalidSiteExists = siteRepository.site_exists("@@//");

        assertTrue(oldSiteExists, "The old site should still exist in the repository.");
        assertFalse(invalidSiteExists, "The invalid site name should not exist in the repository.");

    }
}
