package uk.ac.cf.spring.team_4_project.staff;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.security.config.http.MatcherType.mvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
public class StaffControllerTests {
    @Autowired
    private StaffRepository staffRepository;

    private Staff staff;

    @Autowired
    private MockMvc mvc;

    public void setUp() {
        // Prepare a staff object for testing
        staff = new Staff();
        staff.setEmail("test@example.com");
        staff.setFirstname("John");
        staff.setSurname("Doe");
        staff.setSite_id(1L);  // Example site ID
    }
    @Test
    public void siteaddedToDatabase(){
        // Given
        Staff staff = new Staff("John","Doe","test@example.com","d",1L);
        int initial_count = Integer.parseInt((String) staffRepository.check_staff_count().get(0));

        // When
        staffRepository.save(staff);
        int final_count = Integer.parseInt((String) staffRepository.check_staff_count().get(0));

        // Then
        assertEquals(initial_count + 1, final_count);
    }
    @Test
    public void successfulRedirectWhenSiteSubmitted() throws Exception {

        // Given
        MvcResult result = mvc.perform(
                        post("/newStaff")
                                .with(csrf()).param("firstname","John").param("surname","Doe").param("email","johnDoe@gmail.com").param("site_id", String.valueOf(2L)))
                .andExpect(status().is3xxRedirection())
                .andReturn();

        // When
        String redirected_url = result.getResponse().getRedirectedUrl();

        // Then
        assertEquals(redirected_url, "http://localhost/authenticate");
    }

}

