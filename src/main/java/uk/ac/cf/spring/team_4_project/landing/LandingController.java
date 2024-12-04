package uk.ac.cf.spring.team_4_project.landing;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LandingController {
    @GetMapping("/")
    public ModelAndView landing() {
        return new ModelAndView("landing");
    }

    // Practice form template
    @GetMapping("/form-template")
    public String form(){
        return "form_template";
    }
}
