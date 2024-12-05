package uk.ac.cf.spring.team_4_project.clockInOut;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.DirtiesContext;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class clockInOutVisitorTests {
    @Autowired
    private ClockInOutService clockInOutService;
    @Autowired
    private JdbcTemplate jdbc;

    // visitor tests
    @Test
    public void checkVisitorIsNotCheckedInWhenNotAuthorised() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        createTestVisitor("visitors", 0, start, end);
        clockInOutService.clockControl(visitorTestQR("visitors", start, end));
        String sql = "SELECT COUNT(*) FROM clock_in_out_visitor";
        List<Byte> visitor_clock_count_raw = jdbc.queryForList(sql, Byte.class);
        byte visitor_clock_count = visitor_clock_count_raw.get(0);


        assertTrue(outputStream.toString().contains("Not authorised"));
        assertEquals(0, visitor_clock_count);
    }

    @Test
    public void checkVisitorIsCheckedInWhenAuthorised() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);
        createTestVisitor("visitors", 1, start, end);

        clockInOutService.clockControl(visitorTestQR("visitors", start, end));
        String sql = "SELECT COUNT(*) FROM clock_in_out_visitor";
        List<Byte> visitor_clock_count_raw = jdbc.queryForList(sql, Byte.class);
        byte visitor_clock_count = visitor_clock_count_raw.get(0);

        assertEquals(1, visitor_clock_count);
    }

    @Test
    public void checkVisitorCheckInValueNotNullWhenTheyScanQRAfterCheckIn() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);
        createTestVisitor("visitors", 1, start, end);

        clockInOutService.clockControl(visitorTestQR("visitors", start, end));
        clockInOutService.clockControl(visitorTestQR("visitors", start, end));

        String count = "SELECT COUNT(*) FROM clock_in_out_visitor";
        String clock_out = "SELECT clock_out_time FROM clock_in_out_visitor";

        List<Byte> visitor_clock_count_raw = jdbc.queryForList(count, Byte.class);
        List<Object> visitor_clock_out_raw = jdbc.queryForList(clock_out, Object.class);

        byte visitor_clock_count = visitor_clock_count_raw.get(0);
        Object visitor_clock_out = visitor_clock_out_raw.get(0);

        assertNotNull(visitor_clock_out);
        assertEquals(1, visitor_clock_count);
    }

    // Staff tests

    @Test
    public void checkWhenStaffCheckInRowIsAdded() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);

        createTestStaff("staff", start, end);
        clockInOutService.clockControl(staffTestQR("staff", start, end));

        String sql = "SELECT COUNT(*) FROM clock_in_out_staff";

        List<Byte> num_rows_raw = jdbc.queryForList(sql, Byte.class);
        byte num_rows = num_rows_raw.get(0);

        assertEquals(1, num_rows);
    }

    @Test
    public void checkStaffCheckInValueNotNullWhenTheyScanQRAfterCheckIn() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);
        createTestStaff("staff", start, end);

        clockInOutService.clockControl(staffTestQR("staff", start, end));
        clockInOutService.clockControl(staffTestQR("staff", start, end));

        String count = "SELECT COUNT(*) FROM clock_in_out_staff";
        String clock_out = "SELECT clock_out_time FROM clock_in_out_staff";

        List<Byte> staff_clock_count_raw = jdbc.queryForList(count, Byte.class);
        List<Object> staff_clock_out_raw = jdbc.queryForList(clock_out, Object.class);

        byte staff_clock_count = staff_clock_count_raw.get(0);
        Object staff_clock_out = staff_clock_out_raw.get(0);

        assertNotNull(staff_clock_out);
        assertEquals(1, staff_clock_count);
    }

    // General tests with bad credentials

    @Test
    public void checkNothingAddedToVisitorClockTableIfQRWrongLength() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);
        createTestVisitor("visitors", 1, start, end);

        clockInOutService.clockControl(visitorTestQR("visitors//toolong", start, end));

        String sql = "SELECT COUNT(*) FROM clock_in_out_visitor";
        List<Byte> len_clock_visitors_raw = jdbc.queryForList(sql, Byte.class);
        byte len_clock_visitors = len_clock_visitors_raw.get(0);

        assertEquals(0, len_clock_visitors);
    }

    @Test
    public void checkWhenEmailIsWrongNothingIsAddedToStaffClockTable() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);

        createTestStaff("staff", start, end);
        clockInOutService.clockControl(badStaffTestQR("staff", start, end));

        String sql = "SELECT COUNT(*) FROM clock_in_out_staff";

        List<Byte> num_rows_raw = jdbc.queryForList(sql, Byte.class);
        byte num_rows = num_rows_raw.get(0);

        assertEquals(0, num_rows);
    }

    @Test
    public void checkWhenEmailIsNotAnEMailNothingIsAddedToStaffClockTable() throws Exception {
        LocalDateTime start = LocalDateTime.now().minusDays(2);
        LocalDateTime end = LocalDateTime.now().plusDays(2);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        createTestStaff("staff", start, end);
        clockInOutService.clockControl(badEmailTestQR("staff", start, end));

        String sql = "SELECT COUNT(*) FROM clock_in_out_staff";

        List<Byte> num_rows_raw = jdbc.queryForList(sql, Byte.class);
        byte num_rows = num_rows_raw.get(0);

        assertTrue(outputStream.toString().contains("Bad email"));
        assertEquals(0, num_rows);
    }

    // methods to set up tests

    public void createTestVisitor(String table, int authorisation, LocalDateTime start, LocalDateTime end) {
        HashDetails hashDetails = new HashDetails();
        VisitorDetails test_visitor = new VisitorDetails();
        // set visitor details
        test_visitor.setFirstname("Mike");
        test_visitor.setSurname("Tyson");
        test_visitor.setEmail("mikeT@gmail.com");
        test_visitor.setOrganisation("WBC");
        test_visitor.setStart_time(start);
        test_visitor.setEnd_time(end);
        test_visitor.setSite_id(1L);
        // create list for token hashing
        List<Object> newArr = new ArrayList<>();
        newArr.add(table);
        newArr.add("//");
        newArr.add(test_visitor.getEmail());
        newArr.add("//");
        newArr.add(test_visitor.getFirstname());
        newArr.add(test_visitor.getSurname());
        newArr.add(test_visitor.getStart_time());
        newArr.add(test_visitor.getEnd_time());
        newArr.add(1);
        newArr.add("ROLE_VISITOR");
        // set hashed token
        test_visitor.setToken(hashDetails.hashList(newArr));
        // adding visitor to the db
        String sql = "INSERT INTO visitors (firstname, surname, email, organisation, token, start_time, end_time, site_id, authorisation)" +
                "VALUES (?,?,?,?,?,?,?,?,?)";
        jdbc.update(sql,
                test_visitor.getFirstname(),
                test_visitor.getSurname(),
                test_visitor.getEmail(),
                test_visitor.getOrganisation(),
                test_visitor.getToken(),
                test_visitor.getStart_time(),
                test_visitor.getEnd_time(),
                test_visitor.getSite_id(),
                authorisation);

    }

    public String visitorTestQR(String table, LocalDateTime start, LocalDateTime end) {
        List<Object> newList = new ArrayList<>();
        newList.add(table);
        newList.add("//");
        newList.add("mikeT@gmail.com");
        newList.add("//");
        newList.add("Mike");
        newList.add("Tyson");
        newList.add(start);
        newList.add(end);
        newList.add(1);
        newList.add("ROLE_VISITOR");

        StringBuilder concatList = new StringBuilder();
        for (Object item : newList) {
            concatList.append(item);
        }
        return concatList.toString();
    }

    public void createTestStaff(String table, LocalDateTime start, LocalDateTime end) {
        HashDetails hashDetails = new HashDetails();
        // create list for token hashing
        List<Object> newArr = new ArrayList<>();
        newArr.add(table);
        newArr.add("//");
        newArr.add("spectreH@gmail.com");
        newArr.add("//");
        newArr.add("Harvey");
        newArr.add("Spectre");
        newArr.add(1);
        newArr.add("ROLE_STAFF");
        // adding staff member to the db
        String sql = "INSERT INTO staff (firstname, surname, email, token, site_id)" +
                "VALUES (?,?,?,?,?)";
        jdbc.update(sql,
                "Harvey",
                "Spectre",
                "spectreH@gmail.com",
                hashDetails.hashList(newArr),
                1);

    }

    public String staffTestQR(String table, LocalDateTime start, LocalDateTime end) {
        List<Object> newList = new ArrayList<>();
        newList.add(table);
        newList.add("//");
        newList.add("spectreH@gmail.com");
        newList.add("//");
        newList.add("Harvey");
        newList.add("Spectre");
        newList.add(1);
        newList.add("ROLE_STAFF");

        StringBuilder concatList = new StringBuilder();
        for (Object item : newList) {
            concatList.append(item);
        }
        return concatList.toString();
    }

    public String badStaffTestQR(String table, LocalDateTime start, LocalDateTime end) {
        List<Object> newList = new ArrayList<>();
        newList.add(table);
        newList.add("//");
        newList.add("spectreH@badmail.com");
        newList.add("//");
        newList.add("Harvey");
        newList.add("Spectre");
        newList.add(1);
        newList.add("ROLE_STAFF");

        StringBuilder concatList = new StringBuilder();
        for (Object item : newList) {
            concatList.append(item);
        }
        return concatList.toString();
    }

    public String badEmailTestQR(String table, LocalDateTime start, LocalDateTime end) {
        List<Object> newList = new ArrayList<>();
        newList.add(table);
        newList.add("//");
        newList.add("spectreHimnotanemail.com");
        newList.add("//");
        newList.add("Harvey");
        newList.add("Spectre");
        newList.add(1);
        newList.add("ROLE_STAFF");

        StringBuilder concatList = new StringBuilder();
        for (Object item : newList) {
            concatList.append(item);
        }
        return concatList.toString();
    }
}
