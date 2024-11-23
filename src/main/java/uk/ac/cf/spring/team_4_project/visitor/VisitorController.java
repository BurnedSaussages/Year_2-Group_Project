package uk.ac.cf.spring.team_4_project.visitor;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/visitor")
@Controller
public class VisitorController {
    @GetMapping("/authenticate")
    public String visitorAuth() {
        return "visitors/visitor_authenticate";
    }
    @GetMapping("/request-access")
    public String visitorRequestAccess() {
        return "visitors/request_site_access";
    }
}
