package uk.ac.cf.spring.team_4_project.contact;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ContactController {
    @GetMapping("/contact")
    public String test() {
        return "contact";
    }
}
