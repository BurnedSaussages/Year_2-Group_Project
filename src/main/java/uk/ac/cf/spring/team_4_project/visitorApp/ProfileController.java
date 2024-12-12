package uk.ac.cf.spring.team_4_project.visitorApp;

import org.springframework.cglib.core.Local;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import jakarta.validation.constraints.Email;
import org.springframework.cglib.core.Local;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.staff.StaffService;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;
import uk.ac.cf.spring.team_4_project.visitor.emailService.EmailService;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Controller
public class ProfileController {
    private final ProfileTools profileTools;
    private final VisitorService visitorService;
    private final StaffService staffService;
    private final EmailService emailService;
    private byte siteID;

    public ProfileController(ProfileTools profileTools, StaffService staffService, VisitorService visitorService, EmailService emailService){
        this.profileTools = profileTools;
        this.visitorService = visitorService;
        this.emailService = emailService;
        this.staffService = staffService;
    }

    @GetMapping("/visitor-app")
    public ModelAndView getProfiles(Authentication authentication) {
        System.out.println(authentication);
        OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        OAuth2User staff = oAuth2AuthenticationToken.getPrincipal();
        String staffEmail = staff.getAttribute("email");
        siteID = staffService.getSiteIDForQR(staffEmail).get(0);
        ModelAndView modelAndView = new ModelAndView("profile/visitorApp");
        List<Profile> profiles = profileTools.getProfiles(siteID);
        modelAndView.addObject("profileList", profiles);
        System.out.println(profileTools.getLocationName(siteID));
        modelAndView.addObject("siteName", profileTools.getLocationName(siteID));
        return modelAndView;
    }
    @PostMapping("/visitor-app")
    public ModelAndView approveOrDeny(@RequestParam("action") String action, @RequestParam("id") String stringID) throws Exception {
        ModelAndView modelAndView;
        int visitorID = Integer.parseInt(stringID);
        List<Profile> profiles = profileTools.getProfiles(siteID);
        Profile profile = profileTools.getProfileById(visitorID, profiles);
        if (profile == null) {
            return new ModelAndView("redirect:/visitor-app");
        }
        if (!Objects.equals(profile.getVisitorID(), "0")) {
            if ("approve".equals(action)) {
                // Build token for email submission
                Map<String, Object> details = visitorService.getUserInfo(profile.getEmail());
                StringBuilder qr_string = new StringBuilder();
                qr_string.append("visitors//");
                qr_string.append(profile.getEmail());
                qr_string.append("//");
                qr_string.append(details.get("firstname"));
                qr_string.append(details.get("surname"));
                qr_string.append(details.get("organisation"));
                LocalDateTime start_time = ((Timestamp) details.get("start_time")).toLocalDateTime();
                LocalDateTime end_time = ((Timestamp) details.get("end_time")).toLocalDateTime();
                qr_string.append(start_time.toString());
                qr_string.append(end_time.toString());
                qr_string.append(details.get("site_id"));
                qr_string.append(details.get("1"));
                qr_string.append(details.get("ROLE_VISITOR"));
                // Accept profile
                System.out.println("Approved profile: " + profile.getName());
                profileTools.acceptProfile(visitorID);


                emailService.sendAcceptanceEmail(profile.getEmail(), profile.getName(), qr_string.toString());
            } else if ("deny".equals(action)) {
                System.out.println("Denied profile: " + profile.getName());
                profileTools.deleteProfile(visitorID);
            }
            profiles.remove(profile);
        } else {
            System.out.println("Returned Default profile");
        }
        modelAndView = new ModelAndView("profile/visitorApp");
        modelAndView.addObject("profileList", profiles);

        return modelAndView;
    }
}