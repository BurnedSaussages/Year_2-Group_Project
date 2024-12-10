package uk.ac.cf.spring.team_4_project.clockInOut;

import org.apache.catalina.util.ToStringUtil;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.SQLWarningException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class TriggerAndEventSchedulerTests {
    @Autowired
    JdbcTemplate jdbc;

    // Ensuring that the logic in the event scheduler 'auto_delete_details' doesn't remove visitors whose end_time date isn't >= 90 days difference compared to the current date
    @Test
    public void checkVisitorNotRemovedWhenDifferenceLessThanNinetyDays() throws Exception {
        String create_visitors = "INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)" +
                "VALUES" +
                "('Benjamin', 'Franklin', 'US Government', 'benF@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 50 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 15 DAY), 1, 1)," +
                "('John', 'Kennedy', 'US Government', 'JFK@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 100 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 89 DAY), 1, 1)," +
                "('Jim', 'Kirk', 'Star Fleet', 'kirkJ@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 90 DAY), TIMESTAMP(CURRENT_DATE + INTERVAL 10 DAY), 1, 1)";
        jdbc.execute(create_visitors);

        String delete_if_90 = "DELETE";

    }

}
