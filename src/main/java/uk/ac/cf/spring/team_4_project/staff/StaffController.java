package uk.ac.cf.spring.team_4_project.staff;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class StaffController {

    @GetMapping("/staff/homepage")
    public ModelAndView staffHomepage(){
        return new ModelAndView("staff/staff_homepage");

    }
}
