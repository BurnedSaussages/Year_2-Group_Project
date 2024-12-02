package uk.ac.cf.spring.team_4_project.visitors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import uk.ac.cf.spring.team_4_project.hash.HashDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;

import java.util.ArrayList;
import java.util.List;

@WebMvcTest
public class VisitorTokenTests {
    @Autowired
    private VisitorService visitorService;
    public VisitorTokenTests(VisitorService aVisitorService) {
        this.visitorService = aVisitorService;
    }
    @Test
    public void CheckVisitorServiceAddsTokenToDatabase() throws Exception {
        HashDetails hashDetails = new HashDetails();
        List<Object> testDetails = new ArrayList<>();

        testDetails.add("Bob");
        testDetails.add("marley");

//        visitorService.

    }
}
