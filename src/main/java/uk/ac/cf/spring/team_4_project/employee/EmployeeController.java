package uk.ac.cf.spring.team_4_project;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class addNewEmpl {

    @GetMapping("/newEmpl")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee()); // Assuming Employee is a POJO class
        return "newEmployee";  // This will return the Thymeleaf template
    }

    @PostMapping("/newEmpl")
    public String submitForm(@ModelAttribute Employee employee) {
        // Handle employee object, save to database, etc.
        return "redirect:/success";  // Redirect to a success page or display confirmation
    }
}
