package uk.ac.cf.spring.team_4_project.visitors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class VisitorTokenTests {
    @Autowired
    private VisitorService visitorService;
    @Autowired
    private JdbcTemplate jdbc;
    @Test
    public void CheckVisitorServiceAddsTokenWithCorrectDetailsToDatabase() throws Exception {
        // instantiating hashDetails
        HashDetails hashDetails = new HashDetails();

        // instantiating visitor
        VisitorDetails visitor = new VisitorDetails();

        // setting the visitor values
        visitor.setFirstname("Bob");
        visitor.setSurname("Marley");
        visitor.setEmail("bmarley@gmail.com");
        visitor.setOrganisation("Reggae");
        visitor.setStart_time(LocalDateTime.parse("2025-03-03T08:30"));
        visitor.setEnd_time(LocalDateTime.parse("2025-03-05T18:30"));
        visitor.setSite_id(2L);
        visitor.setToken((visitorService.getHashedToken(hashDetails, visitor.getFirstname(), visitor.getSurname(), visitor.getEmail(), visitor.getOrganisation(),
                visitor.getStart_time(), visitor.getEnd_time(), visitor.getSite_id(), 1, "ROLE_VISITOR")));

        // adding visitor to the database
        visitorService.addVisitor(visitor);
        System.out.println(visitor.getStart_time());

        //getting the token from the database
        String sql = "SELECT token FROM visitors WHERE email = ?";
        String tokenInDb = jdbc.queryForObject(sql, String.class, visitor.getEmail());

        // putting details into list for hashChecker function
        List<Object> testDetailsConcatenated = new ArrayList<>();
        testDetailsConcatenated.add("visitors//");
        testDetailsConcatenated.add(visitor.getEmail());
        testDetailsConcatenated.add("//");
        testDetailsConcatenated.add(visitor.getFirstname());
        testDetailsConcatenated.add(visitor.getSurname());
        testDetailsConcatenated.add(visitor.getOrganisation());
        testDetailsConcatenated.add(visitor.getStart_time());
        testDetailsConcatenated.add(visitor.getEnd_time());
        testDetailsConcatenated.add(visitor.getSite_id());
        testDetailsConcatenated.add(1);
        testDetailsConcatenated.add("ROLE_VISITOR");

        // assertTrue if hashed token details are correct
        assertTrue(hashDetails.hashChecker(tokenInDb, testDetailsConcatenated));
    }
}
