package uk.ac.cf.spring.team_4_project.visitorApp;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.staff.StaffService;

import java.util.List;
import java.util.Objects;

@Controller
public class ProfileController {
    private final ProfileTools profileTools;
    private final StaffService staffService;

    private byte siteID;

    public ProfileController(ProfileTools profileTools, StaffService staffService){
        this.profileTools = profileTools;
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
    public ModelAndView approveOrDeny(@RequestParam("action") String action, @RequestParam("id") String stringID) {
        ModelAndView modelAndView;
        System.out.println(stringID);
        int visitorID = Integer.parseInt(stringID);
        List<Profile> profiles = profileTools.getProfiles(siteID);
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