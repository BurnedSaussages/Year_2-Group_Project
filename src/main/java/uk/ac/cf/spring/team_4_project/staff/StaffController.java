package uk.ac.cf.spring.team_4_project.staff;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StaffController {

    private final StaffService staffService;

    @Autowired
    public StaffController(StaffService staffService){
        this.staffService = staffService;
    }
    @GetMapping("/staff/login")
    public String staffLogin(HttpSession session){

        //authetciate staff using google idp or microsoft
        //return token
        //compare token email to see if it matches existing staff email in database
        //if exists go to staff homepage
        //else redirect to error page
        //option to cancel authetication with re-direct
        return "";
    }
    @GetMapping("/secured")
    public String Secured(){
        return "Hello Secured";
    }
}
