//package uk.ac.cf.spring.team_4_project.visitors;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
//import uk.ac.cf.spring.team_4_project.hashing.HashDetails;
//import uk.ac.cf.spring.team_4_project.qr.QrCode;
//import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
//import uk.ac.cf.spring.team_4_project.visitor.VisitorService;
//
//import javax.imageio.ImageIO;
//import java.awt.image.BufferedImage;
//import java.io.ByteArrayOutputStream;
//import java.io.File;
//import java.time.LocalDateTime;
//import java.util.Base64;
//
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class VisitorRequestQRCodeTests {
//    @Autowired
//    MockMvc mvc;
//
//    QrCode qr = new QrCode();
//
//    @Autowired
//    VisitorService visitorService;
//    @Test
//    public void qrCodeShouldRepresentVisitorToken(){
//        // Given
//        LocalDateTime time1 = LocalDateTime.of(2025, 12, 11, 23, 43);
//        LocalDateTime time2 = LocalDateTime.of(2026, 12, 11, 23, 43);
//
//        VisitorDetails user = new VisitorDetails("Ariana", "Grande", "ag@gmail.com", "Pop Music", "example_token", time1, time2, 2);
//        String expected_string = "example token";
//
//    }
//}