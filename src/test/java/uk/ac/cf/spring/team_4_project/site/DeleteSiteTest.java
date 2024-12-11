package uk.ac.cf.spring.team_4_project.site;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class DeleteSiteTest {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private SiteRepository siteRepository;
    @Test
    @WithMockUser(roles = "ADMIN")
    public void DeleteSite() throws Exception {
        Site testSite = new Site();
        testSite.setLocation_name("New Location");
        siteRepository.create_site(testSite);

        MvcResult result = mvc.perform(
                post("/staff/delete-site/{locationName}","New Location")
                .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andReturn();
        boolean siteExists = siteRepository.site_exists("New Location");
        assertFalse(siteExists, "The site should be deleted from the repository.");
    }

}
