package uk.ac.cf.spring.team_4_project.visitor;
import uk.ac.cf.spring.team_4_project.staff.*;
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
    // dependency injection for visitor service code
    private final VisitorService visitorService;
    private final StaffService staffService;
    public VisitorController(VisitorService aVisitorService, StaffService aStaffService) {
        this.visitorService = aVisitorService;
        this.staffService = aStaffService;
    }
    // This will take users to the continue with google page
    @GetMapping("/authenticate")
    public String visitorAuth() {
        return "visitors/visitor_authenticate";
    }
    @GetMapping("/request-access")
    public String visitorRequestAccess(Authentication authentication, HttpSession session) {
        if (authentication instanceof OAuth2AuthenticationToken) {
            OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
            OAuth2User user = oAuth2AuthenticationToken.getPrincipal();
            String name = user.getAttribute("name");
            String email = user.getAttribute("email");
            if(staffService.checkStaff(email)){
                return "redirect:/staff/homepage";
            }//checks if oauth token with the authenticated user email mathces an email in the staff database
            // get the session for the user
            VisitorDetails visitor = (VisitorDetails) session.getAttribute("visitor");
            // if null (it should be), then will set teh current values for the visitor using the visitor service interface
            if (visitor == null) {
                visitor = visitorService.createVisitor(name, email);
                session.setAttribute("visitor", visitor);
            }
        }
        // this returns the request_site_access template
        return "visitors/request_site_access";
    }
    //new Visitor controller here that take code above and redirects the user to their homepage
    //can then create the visitor service
}
