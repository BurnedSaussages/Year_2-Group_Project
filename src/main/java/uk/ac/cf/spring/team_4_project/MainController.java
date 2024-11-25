package uk.ac.cf.spring.team_4_project;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Objects;

@Controller
public class MainController {
    private final ProfileTools profileTools;
    private final User user;

    public MainController (ProfileTools profileTools, User user){
        this.profileTools = profileTools;
        this.user = user;
    }

    @GetMapping("/")
    public String homePage() {
        return "/html/homePage";
    }

    @GetMapping("/visitor-app")
    public ModelAndView getProfiles() {
        if (Objects.equals(user.getRole(), "staff") || Objects.equals(user.getRole(), "manager")){
            ModelAndView modelAndView = new ModelAndView("html/visitorApp");
            List<Profile> profiles = profileTools.getProfiles();
            modelAndView.addObject("profileList", profiles);
            return modelAndView;
        }
        return new ModelAndView("redirect:/");
    }
    @PostMapping("/visitor-app")
    public ModelAndView approveOrDeny(@RequestParam("action") String action, @RequestParam("id") String stringID) {
        ModelAndView modelAndView;
        System.out.println(stringID);
        int visitorID = Integer.parseInt(stringID);
        List<Profile> profiles = profileTools.getProfiles();
        Profile profile = profileTools.getProfileById(visitorID, profiles);
        if (profile == null) {
            return new ModelAndView("redirect:/visitor-app");
        }
        if (!Objects.equals(profile.getVisitorID(), "0")) {
            if ("approve".equals(action)) {
                System.out.println("Approved profile: " + profile.getName());
                profileTools.acceptProfile(user.getStaffID(), visitorID);
            } else if ("deny".equals(action)) {
                System.out.println("Denied profile: " + profile.getName());
                profileTools.deleteProfile(visitorID);
            }
            profiles.remove(profile);
        } else {
            System.out.println("Returned Default profile");
        }
        modelAndView = new ModelAndView("html/visitorApp");
        modelAndView.addObject("profileList", profiles);

        return modelAndView;
    }
}