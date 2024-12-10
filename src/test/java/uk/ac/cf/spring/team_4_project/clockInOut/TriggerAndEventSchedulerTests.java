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

    @BeforeEach
    public void setCurrentTime() {
        // Adding user whose end time is less than 90 days
        String addUserForLessThan90Days = "INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)" +
                "VALUES ('Benjamin', 'Franklin', 'United States Government', 'FranklinB@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 100 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 70 DAY), 1, 1)";
        jdbc.update(addUserForLessThan90Days);
        System.out.println(jdbc.queryForList("SELECT * FROM visitors WHERE email = 'FranklinB@gmail.com'").get(0));
        System.out.println(jdbc.queryForList("SELECT CURRENT_DATE, CURRENT_TIME").get(0));

        System.out.println(jdbc.queryForList("SHOW EVENTS FROM team_4_project_db"));

        Instant currentTime = (Instant.now().plus(1, ChronoUnit.DAYS)).truncatedTo(ChronoUnit.DAYS);
        Long newUnixConvertedTime = currentTime.getEpochSecond();
        jdbc.execute("SET TIMESTAMP = " + newUnixConvertedTime);
    }
    @AfterEach
    public void fixCurrentTime() {
        jdbc.execute("SET TIMESTAMP = DEFAULT");
    }

    @Test
    public void checkVisitorsAreNotRemovedBeforeNinetyDays() throws Exception {
        // Setting time so that the event schedulers run
//        Instant currentTime = (Instant.now().plus(1, ChronoUnit.DAYS).plus(1, ChronoUnit.HOURS)).truncatedTo(ChronoUnit.DAYS);
//        Long unixConvertedTime = currentTime.getEpochSecond();
//        jdbc.execute("SET TIMESTAMP = " + unixConvertedTime);
        System.out.println(jdbc.queryForList("SELECT * FROM visitors WHERE email = 'FranklinB@gmail.com'").get(0));
        System.out.println(jdbc.queryForList("SELECT CURRENT_DATE, CURRENT_TIME").get(0));

        String sql = "SELECT COUNT(*) FROM visitors WHERE email = 'FranklinB@gmail.com'";
        List<Integer> count_raw = jdbc.queryForList(sql, Integer.class);
        int count = count_raw.get(0);
        assertEquals(0, count);
    }

}
