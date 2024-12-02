package uk.ac.cf.spring.team_4_project.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.staff.StaffServiceImpl;

@Controller
public class SecurityController {

    private StaffServiceImpl staffService;

    public SecurityController(StaffServiceImpl aStaffService) {
        this.staffService = aStaffService;
    }

    @GetMapping("/authenticate")
    public String visitorAuth() {
        return "visitors/visitor_authenticate";
    }
    @GetMapping("/visitor_staff_redirect")
    public String checkUserStaff(Authentication authentication) {
        if (authentication instanceof OAuth2AuthenticationToken) {
            OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
            OAuth2User user = oAuth2AuthenticationToken.getPrincipal();
            String email = user.getAttribute("email");
            if(staffService.checkStaff(email)){
                return "staff/staff_homepage"; //This is wrong
            }
        }
        return "redirect:visitor/request-access";
    } //put the redirects here
}
