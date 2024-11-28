package uk.ac.cf.spring.team_4_project.visitor;
import uk.ac.cf.spring.team_4_project.staff.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.security.oauth2.core.OAuth2AccessToken;

import java.util.Collection;
import java.util.List;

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
    public ModelAndView visitorRequestAccess(Authentication authentication, HttpSession session) {
        ModelAndView modelAndView = new ModelAndView("visitors/request_site_access");
        // Will code for redirect

        if (authentication instanceof OAuth2AuthenticationToken) {
            OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
            OAuth2User user = oAuth2AuthenticationToken.getPrincipal();
            String name = user.getAttribute("name");
            String email = user.getAttribute("email");
            if(staffService.checkStaff(email)){
                return new ModelAndView("staff/staff_homepage"); //FIX THIS
            }//checks if oauth token with the authenticated user email mathces an email in the staff database
            // get the session for the user
            VisitorDetails visitor = (VisitorDetails) session.getAttribute("visitor");
            // if null (it should be), then will set the current values for the visitor using the visitor service interface
            if (visitor == null) {
                visitor = new VisitorDetails();
                visitorService.addInitDetails(visitor, name, email);
                session.setAttribute("visitor", visitor);
            }
            List sites = visitorService.getSites();
//            System.out.println(visitorService.getSites());
//            System.out.println(visitorService.getStaff(4L));  -- This will not work currently
            modelAndView.addObject("visitorDetails", visitor);
            modelAndView.addObject("sites", sites);
        }
        // this returns the request_site_access template
        return modelAndView;
    }
    @PostMapping("/request-access")
    public ModelAndView completeVisitorRequest(@Valid @ModelAttribute VisitorDetails visitor, BindingResult bindingResult, Model model) {
        ModelAndView modelAndView;
        System.out.println(visitor);
        if (bindingResult.hasFieldErrors()) {
            System.out.println(bindingResult.getAllErrors());
            modelAndView = new ModelAndView("visitors/request_site_access", model.asMap());
            List sites = visitorService.getSites();
            modelAndView.addObject("sites", sites);
        } else {
            modelAndView = new ModelAndView("redirect:/temp/success");
            visitorService.addVisitor(visitor);
        }
        return modelAndView;
    }
    //new Visitor controller here that take code above and redirects the user to their homepage
    //can then create the visitor service
}
