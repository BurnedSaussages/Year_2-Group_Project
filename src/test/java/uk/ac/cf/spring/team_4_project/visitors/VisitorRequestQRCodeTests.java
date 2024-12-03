package uk.ac.cf.spring.team_4_project.visitors;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
public class VisitorRequestQRCodeTests {

    @Autowired
    private MockMvc mvc;

//    @Test
//    @WithMockUser(username = "Lady Gaga", password="bad", authorities = {"OIDC_USER"})
//    public void navbarLoadsCorrectly() throws Exception {
//        // Given
//        MockHttpSession session = new MockHttpSession();
//        VisitorDetails visitor = new VisitorDetails("Lady", "Gaga", "gaga@gmail.com", "pop", "", LocalDateTime.now(), LocalDateTime.now(), 1L, 1L);
//        session.setAttribute("visitorDetails", visitor);
//        System.out.println(session);
//        MvcResult result = mvc
//                .perform(get("/visitor/home").session(session))
//                .andDo(print())
//                .andExpect(status().isOk())
//                .andReturn();
//
//        // When
//        String content = result.getResponse().getContentAsString();
//
//        // Then
//    }
}
