package uk.ac.cf.spring.team_4_project.admin;

import org.opencv.dnn.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AdminController {

    // Admin homepage
    @GetMapping("/admin/home")
    public ModelAndView admin() {
        return new ModelAndView("admin/admin_home");
    }
}
