package uk.ac.cf.spring.team_4_project.site;

import com.google.zxing.qrcode.decoder.Mode;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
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

    @GetMapping("/staff/edit-site")
    public ModelAndView editSite(){
        ModelAndView modelAndView = new ModelAndView("site/edit_site");
        modelAndView.addObject("sites", siteService.get_sites());
        return modelAndView;
    }
    @PostMapping("/staff/delete-site/{locationName}")
    public ModelAndView deleteSite(@PathVariable("locationName") String locationName) {
        siteService.delete_site(locationName); //delete site from db
        return new ModelAndView("redirect:/staff/edit-site");
    }
    @GetMapping("/staff/edit-site/{locationName}")
    public ModelAndView editSitePage(@PathVariable String locationName) {
        ModelAndView modelAndView = new ModelAndView("site/update_site");
        Site site = siteService.findSite(locationName);
        modelAndView.addObject("site", site);
        return modelAndView;
    }
    @PostMapping("/staff/edit-site/{locationName}")
    public ModelAndView updateSitePage(@PathVariable String locationName, @RequestParam("newLocationName") String newLocationName, Model model) {
        if (newLocationName == null || newLocationName.trim().isEmpty()) {
            ModelAndView modelAndView = new ModelAndView("site/update_site", model.asMap());
            modelAndView.addObject("errorMessage", "field can not be empty");
            Site site = siteService.findSite(locationName);
            modelAndView.addObject("site", site);
            return modelAndView;
        }// can not make the name empty
        if (!newLocationName.matches("^[a-zA-Z0-9\\s]+$")) {
            ModelAndView modelAndView = new ModelAndView("site/update_site", model.asMap());
            modelAndView.addObject("errorMessage", "No special characters allowed");
            Site site = siteService.findSite(locationName);
            modelAndView.addObject("site", site);
            return modelAndView;
        }// can not use special characters
        siteService.edit_site(locationName,newLocationName); //update the site with new location name
        return new ModelAndView("redirect:/staff/edit-site");
    }
}
