package uk.ac.cf.spring.team_4_project;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class addNewEmpl {
    @GetMapping("/newEmpl")
    public String newEmployee() {
        return "newEmplFormTH";
    }
}
