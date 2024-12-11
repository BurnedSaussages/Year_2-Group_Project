//package uk.ac.cf.spring.team_4_project.visitors;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
//
//import java.io.File;
//
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class VisitorRequestQRCodeTests {
//
//    private int port;
//    private WebDriver driver;
//
//    @Autowired
//    private MockMvc mvc;
//
//    @BeforeEach
//    void setup() {
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--use-fake-ui-for-media-stream");
//        options.addArguments("--use-fake-device-for-media-stream");
//        options.addArguments("--use-file-for-fake-video-capture=" + new File("src\\main\\resources\\static\\img\\testQR.y4m").getAbsoluteFile());
//        driver = WebDriverManager.chromedriver().capabilities(options).create();
//    }
//
//    @AfterEach
//    void teardown() {
//        driver.quit();
//    }
//
//    @Test
//    @WithMockUser(roles = {"OATH_USER"})
//    public void testQRCodeDisplaysProperly() throws Exception{
//        String qr_string = "visitors//test@gmail.com//testertestorganisation2024-12-18T10:522024-12-25T10:5211ROLE_VISITOR";
//
//        MvcResult result = mvc
//                .perform(
//                get("/visitor/home").param("qrcode", qr_string))
//                .andExpect(status().isOk())
//                .andReturn();
//
//        System.out.println(result.getResponse().getContentAsString());
//
//
//        driver.get("http://localhost:"+port+"/visitor/home");
//
//        boolean isQRCodePresent = driver.findElements(By.tagName("img")).stream()
//                .anyMatch(img -> img.getAttribute("src").contains("data:image/png;base64"));
//
//        assertTrue(isQRCodePresent);
//        driver.quit();
//    }
//}