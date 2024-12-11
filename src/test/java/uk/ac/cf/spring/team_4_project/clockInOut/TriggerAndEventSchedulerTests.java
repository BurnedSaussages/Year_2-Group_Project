package uk.ac.cf.spring.team_4_project.clockInOut;

import org.apache.catalina.util.ToStringUtil;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.jdbc.SQLWarningException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.test.annotation.DirtiesContext;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class TriggerAndEventSchedulerTests {
    @Autowired
    JdbcTemplate jdbc;

    // Ensuring that the logic in the event scheduler 'auto_delete_details' doesn't remove visitors whose end_time date isn't >= 90 days difference compared to the current date
    @Test
    public void checkVisitorNotRemovedWhenDifferenceLessThanNinetyDays() throws Exception {
        // Adding three new users
        String create_visitors = "INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)" +
                "VALUES" +
                "('Benjamin', 'Franklin', 'US Government', 'benF@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 50 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 15 DAY), 1, 1)," +
                "('John', 'Kennedy', 'US Government', 'JFK@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 100 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 89 DAY), 1, 1)," +
                "('Jim', 'Kirk', 'Star Fleet', 'kirkJ@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 90 DAY), TIMESTAMP(CURRENT_DATE + INTERVAL 10 DAY), 1, 1)";
        jdbc.execute(create_visitors);

        // getting a count of all the users currently in the visitors table before the DELETE statement that is used by the event scheduler is used to ensure that there is 17 visitors beforehand
        String getNumberVisitorsFromVisitorsTable = "SELECT COUNT(*) FROM visitors";
        assertEquals(17, jdbc.queryForList(getNumberVisitorsFromVisitorsTable, Integer.class).get(0));

        // Deleting visitors when the difference between the value in the 'end_time' column in the visitors table and teh current date are >= 90 days - used by the event scheduler 'auto_delete_details'
        String delete_if_90 = "DELETE FROM visitors WHERE DATEDIFF(?, end_time) >= 90";
        jdbc.update(delete_if_90, LocalDateTime.now());

        // checking to make sure that no visitors were deleted, as all visitors (included ones added in the test) in the visitors table
        assertEquals(17, jdbc.queryForList(getNumberVisitorsFromVisitorsTable, Integer.class).get(0));
    }
    @Test
    public void checkVisitorIsRemovedWhenDifferenceGreaterOrEqualToNinetyDays() throws Exception {
        // Adding four new users
        String create_visitors = "INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)" +
                "VALUES" +
                "('Benjamin', 'Franklin', 'US Government', 'benF@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 200 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 90 DAY), 1, 1)," +
                "('John', 'Kennedy', 'US Government', 'JFK@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 100 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 91 DAY), 1, 1)," +
                "('Jim', 'Kirk', 'Star Fleet', 'kirkJ@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 200 DAY), TIMESTAMP(CURRENT_DATE - INTERVAL 170 DAY), 1, 1)," +
                "('Tony', 'Stark', 'Avengers', 'starkT@gmail.com', 'token', TIMESTAMP(CURRENT_DATE - INTERVAL 90 DAY), TIMESTAMP(CURRENT_DATE + INTERVAL 10 DAY), 1, 1)";
        jdbc.execute(create_visitors);

        // Getting a count of all the users currently in the visitors table before the DELETE statement that is used by the event scheduler is used to ensure that there is 18 visitors beforehand
        String getNumberVisitorsFromVisitorsTable = "SELECT COUNT(*) FROM visitors";
        assertEquals(18, jdbc.queryForList(getNumberVisitorsFromVisitorsTable, Integer.class).get(0));

        // Deleting visitors when the difference between the value in the 'end_time' column in the visitors table and the current date are >= 90 days - used by the event scheduler 'auto_delete_details'
        String delete_if_90 = "DELETE FROM visitors WHERE DATEDIFF(?, end_time) >= 90";
        jdbc.update(delete_if_90, LocalDateTime.now());

        // Checking to make sure that only 3 visitors were deleted, as only 3 of all visitors (already in visitors table and 4 added) have a difference of greater than or equal to 90 days
        assertEquals(15, jdbc.queryForList(getNumberVisitorsFromVisitorsTable, Integer.class).get(0));
    }
    @Test
    public void checkVisitorsThatForgetToLogOutAreAutomaticallyLoggedOut() throws Exception {
        // Inserting visitors that will have values in 'clock_out_time'
        String insert_complete_visitors_clock_table = "INSERT INTO clock_in_out_visitor (visitor_id, clock_in_time, clock_out_time) VALUES " +
                "(8, TIMESTAMP(CURRENT_TIMESTAMP), TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(6, TIMESTAMP(CURRENT_TIMESTAMP), TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(2, TIMESTAMP(CURRENT_TIMESTAMP), TIMESTAMP(CURRENT_TIMESTAMP))";

        jdbc.execute(insert_complete_visitors_clock_table);

        // Inserting visitors that will NOT have values in 'clock_out_time'
        String insert_incomplete_visitor_clock_table = "INSERT INTO clock_in_out_visitor (visitor_id, clock_in_time) VALUES " +
                "(5, TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(13, TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(9, TIMESTAMP(CURRENT_TIMESTAMP))";

        jdbc.execute(insert_incomplete_visitor_clock_table);

        // Checking that visitors: 8, 6, 2 don't have null values in their clock out column
        String checkVisitorClockOutTime = "SELECT clock_out_time FROM clock_in_out_visitor WHERE visitor_id = ?";

        assertNotNull(jdbc.queryForList(checkVisitorClockOutTime, Object.class, 8));
        assertNotNull(jdbc.queryForList(checkVisitorClockOutTime, Object.class, 6));
        assertNotNull(jdbc.queryForList(checkVisitorClockOutTime, Object.class, 2));

        // Checking that visitors : 5, 13, 9 have null in their clock out column
        assertNull(jdbc.queryForList(checkVisitorClockOutTime, Object.class, 5).get(0));
        assertNull(jdbc.queryForList(checkVisitorClockOutTime, Object.class, 13).get(0));
        assertNull(jdbc.queryForList(checkVisitorClockOutTime, Object.class, 9).get(0));

        // SQL statement used to ensure that visitor is automatically clocked out if not already - event scheduler does this only at midnight every day and also declares and sets a variable that is used to set the clock out time
        String auto_clock_out = "UPDATE clock_in_out_visitor SET clock_out_time = TIMESTAMP(CONCAT(CAST((CURRENT_DATE - INTERVAL 1 DAY) AS VARCHAR(10)), ' ', '23:59:59')) WHERE clock_out_time IS NULL";
        jdbc.execute(auto_clock_out);

        // making sure that there are no rows that have a blank clock out column after statement is run
        String count_empty_clock_out = "SELECT COUNT(*) FROM clock_in_out_visitor WHERE clock_out_time IS NULL";
        assertEquals(0, jdbc.queryForList(count_empty_clock_out, Integer.class).get(0));
    }
    @Test
    public void checkStaffThatForgetToLogOutAreAutomaticallyLoggedOut() throws Exception {
        // Inserting Staff that will have values in 'clock_out_time'
        String insert_complete_staff_clock_table = "INSERT INTO clock_in_out_staff (staff_id, clock_in_time, clock_out_time) VALUES " +
                "(1, TIMESTAMP(CURRENT_TIMESTAMP), TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(3, TIMESTAMP(CURRENT_TIMESTAMP), TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(5, TIMESTAMP(CURRENT_TIMESTAMP), TIMESTAMP(CURRENT_TIMESTAMP))";

        jdbc.execute(insert_complete_staff_clock_table);

        // Inserting staff that will NOT have values in 'clock_out_time'
        String insert_incomplete_staff_clock_table = "INSERT INTO clock_in_out_staff (staff_id, clock_in_time) VALUES " +
                "(10, TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(12, TIMESTAMP(CURRENT_TIMESTAMP))," +
                "(17, TIMESTAMP(CURRENT_TIMESTAMP))";

        jdbc.execute(insert_incomplete_staff_clock_table);

        // Checking that staff members: 1, 3, 5 don't have null values in their clock out column
        String checkStaffClockOutTime = "SELECT clock_out_time FROM clock_in_out_staff WHERE staff_id = ?";

        assertNotNull(jdbc.queryForList(checkStaffClockOutTime, Object.class, 1));
        assertNotNull(jdbc.queryForList(checkStaffClockOutTime, Object.class, 3));
        assertNotNull(jdbc.queryForList(checkStaffClockOutTime, Object.class, 5));

        // Checking that staff members : 10, 12, 17 have null in their clock out column
        assertNull(jdbc.queryForList(checkStaffClockOutTime, Object.class, 10).get(0));
        assertNull(jdbc.queryForList(checkStaffClockOutTime, Object.class, 12).get(0));
        assertNull(jdbc.queryForList(checkStaffClockOutTime, Object.class, 17).get(0));

        // SQL statement used to ensure that staff member is automatically clocked out if not already - event scheduler does this only at midnight every day and also declares and sets a variable that is used to set the clock out time
        String auto_clock_out = "UPDATE clock_in_out_staff SET clock_out_time = TIMESTAMP(CONCAT(CAST((CURRENT_DATE - INTERVAL 1 DAY) AS VARCHAR(10)), ' ', '23:59:59')) WHERE clock_out_time IS NULL";
        jdbc.execute(auto_clock_out);

        // making sure that there are no rows that have a blank clock out column after statement is run
        String count_empty_clock_out = "SELECT COUNT(*) FROM clock_in_out_staff WHERE clock_out_time IS NULL";
        assertEquals(0, jdbc.queryForList(count_empty_clock_out, Integer.class).get(0));
    }
    @Test
    public void checkThatVisitorsCannotCheckInBeforeTheirStartTime() throws Exception {
        // Adding new visitor
        String create_visitor = "INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)" +
                "VALUES ('Benjamin', 'Franklin', 'US Government', 'benF@gmail.com', 'token', TIMESTAMP(CURRENT_TIMESTAMP + INTERVAL 100 DAY), TIMESTAMP(CURRENT_TIMESTAMP + INTERVAL 200 DAY), 1, 1)";
        jdbc.execute(create_visitor);

        try {
            // statement to attempt to clock in visitor
            String clock_in_visitor = "INSERT INTO clock_in_out_visitor (visitor_id, clock_in_time) VALUES (15, CURRENT_TIMESTAMP)";
            jdbc.execute(clock_in_visitor);

        // Expect error
        } catch (TransientDataAccessException e) {
            assertTrue(e.getMessage().contains("Site access is yet to commence"));
        }
    }
    @Test
    public void checkThatVisitorsCannotCheckInAfterTheirEndTime() throws Exception {
        // Adding new visitor
        String create_visitor = "INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)" +
                "VALUES ('Benjamin', 'Franklin', 'US Government', 'benF@gmail.com', 'token', TIMESTAMP(CURRENT_TIMESTAMP - INTERVAL 100 DAY), TIMESTAMP(CURRENT_TIMESTAMP - INTERVAL 1 DAY), 1, 1)";
        jdbc.execute(create_visitor);

        try {
            // statement to attempt to clock in visitor
            String clock_in_visitor = "INSERT INTO clock_in_out_visitor (visitor_id, clock_in_time) VALUES (15, CURRENT_TIMESTAMP)";
            jdbc.execute(clock_in_visitor);

            // Expect error
        } catch (TransientDataAccessException e) {
            assertTrue(e.getMessage().contains("Site access has now ended"));
        }
    }
    @Test
    public void checkThatDeletingFromVisitorsTableCascadesIntoVisitorClockTable() throws Exception {
        // Adding new visitor
        String create_visitor = "INSERT INTO visitors (firstname, surname, organisation, email, token, start_time, end_time, site_id, authorisation)" +
                "VALUES ('Jim', 'Kirk', 'Star Fleet', 'JamesT@gmail.com', 'token', TIMESTAMP(CURRENT_TIMESTAMP - INTERVAL 100 DAY), TIMESTAMP(CURRENT_TIMESTAMP + INTERVAL 100 DAY), 1, 1)";
        jdbc.execute(create_visitor);

        // Adding new visitor to clock in table
        String clock_in_visitor = "INSERT INTO clock_in_out_visitor (visitor_id, clock_in_time, clock_out_time) VALUES (15, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)";
        jdbc.execute(clock_in_visitor);

        // make sure that the visitor is in the clock in out table
        String check_visitor_in_clock_table = "SELECT COUNT(*) FROM clock_in_out_visitor WHERE visitor_id = 15";
        assertEquals(1, jdbc.queryForList(check_visitor_in_clock_table, Integer.class).get(0));

        // Deleting visitor from visitors table
        String delete_visitor = "DELETE FROM visitors WHERE email = 'JamesT@gmail.com'";
        jdbc.execute(delete_visitor);

        // Check that the visitor has been removed from the clock in out table
        String check_visitor_not_in_clock_table = "SELECT COUNT(*) FROM clock_in_out_visitor WHERE visitor_id = 15";
        assertEquals(0, jdbc.queryForList(check_visitor_not_in_clock_table, Integer.class).get(0));
    }
}

