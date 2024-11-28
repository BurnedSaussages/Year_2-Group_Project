package uk.ac.cf.spring.team_4_project.visitors;

import jakarta.validation.constraints.AssertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorRepository;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class VisitorRequestPermissionTests {
    @Autowired
    private VisitorRepository visitorRepository;

    @Test
    public void checkLengthVisitorsIncreasesByOne() throws Exception {
        VisitorDetails visitor = new VisitorDetails("Bob", "Marley", "boobym@gmail.com", "reggae", "", LocalDateTime.now(), LocalDateTime.now(), 1L, 1L);
        visitorRepository.addVisitor(visitor);

        assertEquals(1, visitorRepository.getCountVisitors().size());
    }

}
