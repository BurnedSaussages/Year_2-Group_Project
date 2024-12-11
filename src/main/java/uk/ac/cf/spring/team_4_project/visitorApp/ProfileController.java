package uk.ac.cf.spring.team_4_project.visitorApp;

import jakarta.validation.constraints.Email;
import org.springframework.cglib.core.Local;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.User;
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
    private User user;

    private final EmailService emailService;

    public ProfileController(ProfileTools profileTools, VisitorService visitorService, User user, EmailService emailService){
        this.profileTools = profileTools;
        this.visitorService = visitorService;
        this.user = user;
        this.emailService = emailService;
    }

    @GetMapping("/visitor-app")
    public ModelAndView getProfiles() {
        if (Objects.equals(user.getRole(), "STAFF") || Objects.equals(user.getRole(), "MANAGER")){
            ModelAndView modelAndView = new ModelAndView("profile/visitorApp");
            List<Profile> profiles = profileTools.getProfiles(user.getStaffID());
            modelAndView.addObject("profileList", profiles);
            System.out.println(profileTools.getLocationName(user.getSiteID()));
            modelAndView.addObject("siteName", profileTools.getLocationName(user.getSiteID()));
            return modelAndView;
        }
        return new ModelAndView("redirect:/");
    }
    @PostMapping("/visitor-app")
    public ModelAndView approveOrDeny(@RequestParam("action") String action, @RequestParam("id") String stringID) throws Exception {
        ModelAndView modelAndView;
        int visitorID = Integer.parseInt(stringID);
        List<Profile> profiles = profileTools.getProfiles(user.getStaffID());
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