package uk.ac.cf.spring.team_4_project.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.staff.StaffServiceImpl;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
public class SecurityController {

    private final StaffServiceImpl staffService;
    private final VisitorService visitorService;


    public SecurityController(StaffServiceImpl aStaffService,VisitorService visitorService) {
        this.visitorService = visitorService;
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
            System.out.println(user);
            String email = user.getAttribute("email");
            String role = determineRole(email);
            updateAuthorities(authentication, role);
            System.out.println(authentication);
            switch (role){
                case "ROLE_ADMIN":
                case "ROLE_STAFF":
                    System.out.println("Go to staff homepage");
                    return "redirect:/staff/homepage";
                case "ROLE_VISITOR":
                    return "redirect:/visitor/home";
                case "ROLE_PRE_VISITOR":
                    return "redirect:/visitor/request-access";
                case "ROLE_WAITING_VISITOR":
                    return "redirect:visitor/visitor_waiting";
                default:
                    return "redirect:/generic-error";
            }
        }
        return "redirect:visitor/request-access";
    } //put the redirects here
    private String determineRole(String email) {
        if (staffService.checkStaff(email)) {
            if (staffService.isAdmin(email)) {
                return "ROLE_ADMIN";
            } else {
                return "ROLE_STAFF";
            }
        }
        if (visitorService.CheckEmail(email)) {
            if (visitorService.getVisitorAuthorisation(email).contains(1)) {
                return "ROLE_VISITOR";
            }else{
                return "ROLE_WAITING_VISITOR";
            }
        }
        System.out.println("pre-visitor");
        return "ROLE_PRE_VISITOR";

    }
    private void updateAuthorities(Authentication authentication, String role) {
        List<GrantedAuthority> updatedAuthorities =
                new ArrayList<>(authentication.getAuthorities());
        updatedAuthorities.add(new SimpleGrantedAuthority(role));
        OAuth2User principal = (OAuth2User) authentication.getPrincipal();
        // Create a new OAuth2AuthenticationToken with updated authorities
        OAuth2AuthenticationToken newAuth = new OAuth2AuthenticationToken(
                principal,
                updatedAuthorities,
                ((OAuth2AuthenticationToken) authentication).getAuthorizedClientRegistrationId()
        );
        SecurityContextHolder.getContext().setAuthentication(newAuth);
    }
}

