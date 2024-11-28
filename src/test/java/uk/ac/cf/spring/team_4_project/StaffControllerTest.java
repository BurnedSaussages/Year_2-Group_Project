package uk.ac.cf.spring.team_4_project;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.employee.StaffRepository;
import uk.ac.cf.spring.team_4_project.employee.Staff;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
  // Ensures changes are rolled back after the test
public class StaffControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private StaffRepository staffRepository;

    @Test
    public void shouldGetOneItem() throws Exception {

        Staff staff = new Staff("John", "Doe", "Doe@gmail.com", 2L);


        MvcResult result = mvc
                .perform(get("/newStaff"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        assertTrue(content.contains("<label class=\"form-label\" for=\"FirstName\">First Name:</label>"));


    }


}



