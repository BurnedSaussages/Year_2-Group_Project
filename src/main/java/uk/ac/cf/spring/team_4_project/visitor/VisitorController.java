package uk.ac.cf.spring.team_4_project.visitor;
import com.google.zxing.WriterException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import uk.ac.cf.spring.team_4_project.qr.QrCode;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uk.ac.cf.spring.team_4_project.staff.*;
import jakarta.servlet.http.HttpSession;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.util.Map.Entry;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.sql.Timestamp;

import static uk.ac.cf.spring.team_4_project.qr.QrCode.getQRCodeImage;

@RequestMapping("/visitor")
@Controller
public class VisitorController {
    // dependency injection for visitor service code
    private VisitorService visitorService;
    private StaffServiceImpl staffService;
    public VisitorController(VisitorService aVisitorService, StaffServiceImpl aStaffService) {
        this.visitorService = aVisitorService;
        this.staffService = aStaffService;
    }
    // This will take users to the continue with google page
//    @GetMapping("/authenticate")
//    public String visitorAuth() {
//        return "visitors/visitor_authenticate";
//    }
    @GetMapping("/request-access")
    public ModelAndView visitorRequestAccess(Authentication authentication, HttpSession session) {
        ModelAndView modelAndView = new ModelAndView("visitors/request_site_access");
        // Will code for redirect

        if (authentication instanceof OAuth2AuthenticationToken) {
            OAuth2AuthenticationToken oAuth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
            OAuth2User user = oAuth2AuthenticationToken.getPrincipal();
            String name = user.getAttribute("name");
            String email = user.getAttribute("email");//checks if oauth token with the authenticated user email mathces an email in the staff database
            // get the session for the user
            System.out.println("In the get" + user);
            VisitorDetails visitor = (VisitorDetails) session.getAttribute("visitor");
            // if null (it should be), then will set the current values for the visitor using the visitor service interface
            if (visitor == null) {
                visitor = new VisitorDetails();
                visitorService.addInitDetails(visitor, name, email);
                session.setAttribute("visitor", visitor);
            }
            List sites = visitorService.getSites();
            modelAndView.addObject("visitorDetails", visitor);
            modelAndView.addObject("sites", sites);
        }
        // this returns the request_site_access template
        return modelAndView;
    }
    @PostMapping("/request-access")
    public ModelAndView completeVisitorRequest(@Valid @ModelAttribute VisitorDetails visitor, BindingResult bindingResult, Model model) {
        ModelAndView modelAndView;
        System.out.println(visitor);
        if (bindingResult.hasFieldErrors()) {
            System.out.println(bindingResult.getAllErrors());
            modelAndView = new ModelAndView("visitors/request_site_access", model.asMap());
            List sites = visitorService.getSites();
            modelAndView.addObject("sites", sites);
        } else {
            modelAndView = new ModelAndView("redirect:/visitor/visitor_waiting");
            HashDetails hashDetails = new HashDetails();
            visitor.setToken(visitorService.getHashedToken(hashDetails, visitor.getFirstname(), visitor.getSurname(), visitor.getEmail(), visitor.getOrganisation(),
                    visitor.getStart_time(), visitor.getEnd_time(), visitor.getSite_id(), 1, "ROLE_VISITOR"));
            visitorService.addVisitor(visitor);
        }
        return modelAndView;
    }
    //new Visitor controller here that take code above and redirects the user to their homepage
    //can then create the visitor service
    @GetMapping("/home")
    public ModelAndView requestVisitorQRCode(HttpSession session, Model model){
        VisitorDetails visitor = (VisitorDetails) session.getAttribute("visitor");
        ModelAndView modelAndView = new ModelAndView("/visitors/visitor_home");
        modelAndView.addObject("visitorDetails", visitor);

        Map<String, Object> visitorDetails = visitorService.getUserInfo(visitor);
        StringBuilder qr_string = new StringBuilder();
        qr_string.append("visitors//");
        qr_string.append(visitor.getEmail());
        qr_string.append("//");
        for (Map.Entry<String, Object> item : visitorDetails.entrySet()){
            if (item.getValue() instanceof Timestamp) {
                Timestamp timestamp = (Timestamp) item.getValue();
                java.time.LocalDateTime localDateTime = timestamp.toLocalDateTime();
                System.out.println("LocalDateTime: " + localDateTime);
                qr_string.append(localDateTime);
            } else{
                qr_string.append(item.getValue());
            }
        }
        modelAndView.addObject("sites", visitorService.getSites());
        // QR Code sourced from https://medium.com/nerd-for-tech/how-to-generate-qr-code-in-java-spring-boot-134adb81f10d
        // Getting the details is subject to change depending on how the visitor login works
        qr_string.append("1");
        qr_string.append("ROLE_VISITOR");
        byte[] image = new byte[0];
        try{
            image = getQRCodeImage(qr_string.toString(),250,250);
        } catch (WriterException | IOException e) {
            e.printStackTrace();
        }
        String qrcode = Base64.getEncoder().encodeToString(image);
        modelAndView.addObject("qrcode", qrcode);
        return modelAndView;
    }
    @GetMapping("/visitor_waiting")
    public String visitorWaitingPage(HttpServletRequest request, HttpServletResponse response,RedirectAttributes redirectAttributes)
    {
        //add alert here
        redirectAttributes.addFlashAttribute("alertMessage", "we are waiting to for the staff approval, can not access site until approval");
        //force logout user here
        SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();
        logoutHandler.logout(request, response, SecurityContextHolder.getContext().getAuthentication());
        return "redirect:/";
    }
}
