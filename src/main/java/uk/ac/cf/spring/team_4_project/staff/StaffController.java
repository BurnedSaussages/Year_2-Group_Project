package uk.ac.cf.spring.team_4_project.staff;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;

import java.util.ArrayList;
import java.util.List;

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
    public ModelAndView submitForm(@ModelAttribute Staff staff, BindingResult result, Model model) {
        // Handle employee object, save to database, etc.
        ModelAndView modelAndView;
        if (result.hasErrors()) {
            modelAndView = new ModelAndView("staff/newStaffFormTH", model.asMap());
            return modelAndView;
            //return modelAndView;// refactor the return to the end.
        }
        else {
            HashDetails hashDetails = new HashDetails();
            List<Object> token_params = new ArrayList<>();
            token_params.add("staff//");
            token_params.add(staff.getEmail());
            token_params.add("//");
            token_params.add(staff.getFirstname());
            token_params.add(staff.getSurname());
            token_params.add(staff.getSite_id());
            token_params.add("ROLE_STAFF");
            staff.setToken(hashDetails.hashList(token_params));
            staffService.save(staff);
            modelAndView = new ModelAndView("redirect:/");
            //return modelAndView; // refactor the return to the end.
        }
        return modelAndView;// Redirect to a success page or display confirmation
    }
}
