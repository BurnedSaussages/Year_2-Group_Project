package uk.ac.cf.spring.team_4_project.visitor;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collection;

@RequestMapping("/visitor")
@Controller
public class VisitorController {

    private VisitorService visitorService;

    public VisitorController(VisitorService aVisitorService) {
        this.visitorService = aVisitorService;
    }

    @GetMapping("/authenticate")
    public String visitorAuth() {
        return "visitors/visitor_authenticate";
    }
    @GetMapping("/request-access")
    public String visitorRequestAccess(Authentication authentication, HttpSession session) {
        // might need to add code to make sure that user has authority of "visitor"
        if (authentication instanceof OAuth2AuthenticationToken) {
            OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
            OAuth2User user = oAuth2AuthenticationToken.getPrincipal();
            String name = user.getAttribute("name");
            String email = user.getAttribute("email");
            VisitorDetails visitor = (VisitorDetails) session.getAttribute("visitor");
            if (visitor == null) {
                visitor = visitorService.createVisitor(name, email);
                session.setAttribute("visitor", visitor);
            }
            return "visitors/request_site_access";
        } else {
            return "redirect:/authenticate";
        }
    }
}
