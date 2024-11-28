package uk.ac.cf.spring.team_4_project.visitorApp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.User;

import java.util.List;
import java.util.Objects;

@Controller
public class ProfileController {
    private final ProfileTools profileTools;
    private User user;

    public ProfileController(ProfileTools profileTools, User user){
        this.profileTools = profileTools;
        this.user = user;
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
    public ModelAndView approveOrDeny(@RequestParam("action") String action, @RequestParam("id") String stringID) {
        ModelAndView modelAndView;
        System.out.println(stringID);
        int visitorID = Integer.parseInt(stringID);
        List<Profile> profiles = profileTools.getProfiles(user.getStaffID());
        Profile profile = profileTools.getProfileById(visitorID, profiles);
        if (profile == null) {
            return new ModelAndView("redirect:/visitor-app");
        }
        if (!Objects.equals(profile.getVisitorID(), "0")) {
            if ("approve".equals(action)) {
                System.out.println("Approved profile: " + profile.getName());
                profileTools.acceptProfile(visitorID);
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