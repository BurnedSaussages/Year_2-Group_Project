package uk.ac.cf.spring.team_4_project.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

//import static uk.ac.cf.spring.team_4_project.employee.StaffService.save;


@Controller
public class AdminController {
    private AdminService staffService;

    public AdminController(AdminService staffService) {
        this.staffService = staffService;
    }


    @GetMapping("/newStaff")
    public ModelAndView showForm() {
        ModelAndView mv = new ModelAndView("newStaffFormTH");
        mv.addObject("staff", new Admin()); // public Employee class
        return mv;  // This will return the Thymeleaf template
    }

    @PostMapping("/newStaff")
    public ModelAndView submitForm(@ModelAttribute Admin staff, BindingResult result, Model model) {
        // Handle employee object, save to database, etc.
        ModelAndView modelAndView;
        if (result.hasErrors()) {
            modelAndView = new ModelAndView("/newStaff", model.asMap());
            return modelAndView;
            //return modelAndView;// refactor the return to the end.
        }
        else {
            staffService.save(staff);
            modelAndView = new ModelAndView("redirect:/");
            //return modelAndView; // refactor the return to the end.
        }
            return modelAndView;// Redirect to a success page or display confirmation
    }
}
