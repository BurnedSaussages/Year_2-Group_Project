package uk.ac.cf.spring.team_4_project.staff;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StaffController {

    @GetMapping("/Staff/Homepage")
    public String Secured(){
        return "Hello this is the staff homepage";
    }
}
