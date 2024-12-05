package uk.ac.cf.spring.team_4_project.errors;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(CustomErrorController.class)
public class ErrorControllerTest {
    @Autowired
    private MockMvc mvc;

    @MockBean
    private HttpServletRequest request;

    @Test
    @WithMockUser
    void handleError_NotFound() throws Exception {
        mvc.perform(get("/error")
                        .requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 404))  // Simulate 404 status
                .andExpect(status().isOk())
                .andExpect(view().name("/error/404"));
    }

    @Test
    @WithMockUser
    void handleError_Forbidden() throws Exception {
        mvc.perform(get("/error")
                        .requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 403))  // Simulate 404 status
                .andExpect(status().isOk())
                .andExpect(view().name("/error/403"));
    }
    @Test
    @WithMockUser
    void handleErrorGenericError() throws Exception {
        mvc.perform(get("/error")
                        .requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 500))  // Simulate 404 status
                .andExpect(status().isOk())
                .andExpect(view().name("/error/generic-error"));
    }

}
