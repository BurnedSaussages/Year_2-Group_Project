package uk.ac.cf.spring.team_4_project.landing;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LandingController {
    @GetMapping("/")
    public String test() {
        return "landing";
    }

    @GetMapping("/form-template")
    public String form(){
        return "form_template";
    }
}
