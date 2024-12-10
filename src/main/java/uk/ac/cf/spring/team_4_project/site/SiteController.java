package uk.ac.cf.spring.team_4_project.site;

import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class SiteController {

    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    @GetMapping("/staff/create-site")
    public ModelAndView createSitePage(){
        ModelAndView modelAndView = new ModelAndView("site/new_site");
        modelAndView.addObject("site", new Site());
        return modelAndView;
    }

    @PostMapping("/staff/create-site")
    public ModelAndView submitForm(@Valid @ModelAttribute Site site, BindingResult result, Model model){
        ModelAndView modelAndView;
        // First checks to see if the Thymeleaf form has any errors submitted
        if(result.hasFieldErrors()){
            System.out.println(model.asMap());
            // Returns the same page with the errors if they exist
            modelAndView = new ModelAndView("site/new_site", model.asMap());
        } else{
            // Checks to see if the site already exists in the database, redirects if not
            if(!siteService.site_exists(site.getLocation_name())){
                modelAndView = new ModelAndView("redirect:/staff/homepage");
                siteService.create_site(site);
            } else{
                modelAndView = new ModelAndView("site/new_site");
                modelAndView.addObject("error", "This site already exists.");
            }
        }
        return modelAndView;
    }
}
