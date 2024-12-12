package uk.ac.cf.spring.team_4_project.staff;

import com.google.zxing.WriterException;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import static uk.ac.cf.spring.team_4_project.qr.QrCode.getQRCodeImage;

@Controller
public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }
    @GetMapping("/staff/homepage")
    public ModelAndView staffHomepage(){
        return new ModelAndView("staff/staff_homepage");
    }
    @GetMapping("/newStaff")
    public ModelAndView showForm() {
        ModelAndView mv = new ModelAndView("staff/newStaffFormTH");
        mv.addObject("staff", new Staff()); // public Employee class
        return mv;  // This will return the Thymeleaf template
    }

    @PostMapping("/newStaff")
    public ModelAndView submitForm(@Valid @ModelAttribute Staff staff, BindingResult result, Model model) {
        // Handle employee object, save to database, etc.
        ModelAndView modelAndView;
        if (result.hasFieldErrors()) {
            System.out.println(result.getAllErrors());
            modelAndView = new ModelAndView("staff/newStaffFormTH", model.asMap());
            return modelAndView;
            //return modelAndView;// refactor the return to the end.
        }
        else {
            // have added code to this else statement to add details the token for the staff member in the correct format.
            HashDetails hashDetails = new HashDetails();
            List<Object> token_params = new ArrayList<>();
            token_params.add("staff//");
            token_params.add(staff.getEmail());
            token_params.add("//");
            token_params.add(staff.getFirstname());
            token_params.add(staff.getSurname());
            token_params.add(staff.getSite_id());
            token_params.add("ROLE_STAFF");
            // This sets the token, by passing in a hashed String of the details above (passes in a list which is concatenated by StringBuilder)
            staff.setToken(hashDetails.hashList(token_params));
            staffService.save(staff);
            modelAndView = new ModelAndView("redirect:/");
            //return modelAndView; // refactor the return to the end.
        }
        return modelAndView;// Redirect to a success page or display confirmation
    }

    // This is for the staffQR page, so that staff members can access their QR page and clock in and out of a site
    @GetMapping("/staff/QR")
    public ModelAndView showStaffQR(Authentication authentication) {
        // Gets details from the oauth2Token to create the QR code and get details from the staff table in the db based on the email used in google authentication
        ModelAndView modelAndView = new ModelAndView("staff/staffQRcode");
        OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        OAuth2User staff = oAuth2AuthenticationToken.getPrincipal();
        String staffEmail = staff.getAttribute("email");

        // Getting forename and surname from the database for staff members
        List<Map<String, Object>> staffTableNames = staffService.getStaffNames(staffEmail);
        String staffTableFirstname = (String) staffTableNames.get(0).get("firstname");
        String staffTableSurname = (String) staffTableNames.get(0).get("surname");
        // this adds the first name and surname to the model and view that can be accessed by thymeleaf
        modelAndView.addObject("staffFirstname", staffTableFirstname);
        modelAndView.addObject("staffSurname", staffTableSurname);

        // This creates the data that will be stored in the qr code
        StringBuilder concatDetails = new StringBuilder();
        List<Object> details_to_concat = new ArrayList<>();

        details_to_concat.add("staff//");
        details_to_concat.add(staffEmail);
        details_to_concat.add("//");
        details_to_concat.add(staffTableFirstname);
        details_to_concat.add(staffTableSurname);
        details_to_concat.add(staffService.getSiteIDForQR(staffEmail).get(0));
        details_to_concat.add("ROLE_STAFF");

        for (Object details : details_to_concat) {
            concatDetails.append(details);
        }

        // Implementing Finn's code from visitor controller with tweaks for staff

        // QR Code sourced from https://medium.com/nerd-for-tech/how-to-generate-qr-code-in-java-spring-boot-134adb81f10d
        byte[] image = new byte[0];
        try{
            image = getQRCodeImage(concatDetails.toString(),250,250);
        } catch (WriterException | IOException e) {
            e.printStackTrace();
        }
        String qrcode = Base64.getEncoder().encodeToString(image);
        modelAndView.addObject("qrcode", qrcode);
        return modelAndView;

    }
}
