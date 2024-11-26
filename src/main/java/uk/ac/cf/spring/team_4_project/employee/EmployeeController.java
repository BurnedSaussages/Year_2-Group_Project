package uk.ac.cf.spring.team_4_project.employee;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }
    @GetMapping("/staff/login")
    public String staffLogin(HttpSession session){
        String email = (String) session.getAttribute("email");
        if(employeeService.staffExists(email)){
            System.out.println("In database");
            return "/Staff/Homepage";
        }else{
            //go to visitor homepage
        }
        //authetciate staff using google idp or microsoft
        //return token
        //compare token email to see if it matches existing staff email in database
        //if exists go to staff homepage
        //else redirect to error page
        //option to cancel authetication with re-direct
        return "";
    }
    @GetMapping("/Staff/Homepage")
    public String Secured(){
        return "Hello this is the staff homepage";
    }
}
