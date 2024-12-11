package uk.ac.cf.spring.team_4_project.staff;

import org.bytedeco.opencv.presets.opencv_core;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class StaffRepositoryImpl implements StaffRepository {
    private final JdbcTemplate jdbc;

    private RowMapper<Staff> staffMapper;

    public StaffRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        setStaffMapper();
    }

    private void setStaffMapper() {
        staffMapper = (rs, rowNum) -> new Staff(
                rs.getString("firstname"),
                rs.getString("surname"),
                rs.getString("email"),
                rs.getString("token"),
                rs.getLong("site_id")
        );
    }
    @Override
    public boolean ifStaffExists(String email) {
        String sql = "SELECT COUNT(*) FROM staff WHERE email = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, email);
        return count > 0;
    }//checks whether that email is in the database and returns true if they are

    @Override
    public List check_staff_count(){
        String sql = "SELECT COUNT (*) From Staff";
        return jdbc.queryForList(sql,String.class);
    }
    @Override
    public boolean isAdmin(String email){
        String sql = "SELECT COUNT(*) FROM staff WHERE email = ? AND role = 'ROLE_ADMIN'";
        Integer count = jdbc.queryForObject(sql, Integer.class, email);
        return count > 0;
    }
    @Override
    public void save(Staff aStaff) { //function is called when data is saved
        insert(aStaff);
    }
    private void insert(Staff aStaff) { //inserts data into the database
        String staffInsertSQL =
                "insert into staff " +
                        "(firstname,surname,site_id, token, email)" +
                        " values (?,?,?,?,?)";
        jdbc.update(staffInsertSQL,
                aStaff.getFirstname(),
                aStaff.getSurname(),
                aStaff.getSite_id(),
                aStaff.getToken(),
                aStaff.getEmail()
        );
    }

    // Getting site_id for QR code
    public List<Byte> getSiteIDForQR(String email) {
        String sql = "SELECT site_id FROM staff WHERE email = ?";
        return jdbc.queryForList(sql, Byte.class, email);
    }

    //Getting forename and surname for staff members
    public List<Map<String, Object>> getStaffNames(String email) {
        String sql = "SELECT firstname, surname FROM staff WHERE email = ?";
        return jdbc.queryForList(sql, email);
    }

    // USED FOR CHECK-IN-OUT

    public List<String> getToken(String email) {
        String sql = "SELECT token FROM staff WHERE email = ?";
        return jdbc.queryForList(sql, String.class, email);
    }
    public List<Long> getStaffId(String email) {
        String sql = "SELECT staff_id FROM staff WHERE email = ?";
        return jdbc.queryForList(sql, Long.class, email);
    }
    public List<Long> isStaffInClockTable(String email) {
        String sql = "SELECT COUNT(*) FROM clock_in_out_staff WHERE staff_id = ?";
        return jdbc.queryForList(sql, Long.class, getStaffId(email).get(0));
    }
    public void clockInStaff(String email, LocalDateTime request_time) {
        String sql = "INSERT INTO clock_in_out_staff" + "(staff_id, clock_in_time)" + "VALUES(?,?)";
        jdbc.update(sql,
                getStaffId(email).get(0),
                request_time);
    }
    @Override
    public List<Object> latestStaffClockEntry(String email) {
        String sql = "SELECT clock_out_time FROM clock_in_out_staff " +
                "WHERE staff_clock_id = (SELECT MAX(staff_clock_id) FROM clock_in_out_staff WHERE staff_id = ?)";
        return jdbc.queryForList(sql, Object.class, getStaffId(email).get(0));
    }
    public void clockOutStaff(String email, LocalDateTime request_time) {
        String sql = "UPDATE clock_in_out_staff SET clock_out_time = ? WHERE staff_clock_id = ?";
        jdbc.update(sql,
                request_time,
                getLatestStaffEntryId(email).get(0));
    }
    public List<Long> getLatestStaffEntryId(String email) {
        String sql = "SELECT staff_clock_id FROM clock_in_out_staff " +
                "WHERE staff_clock_id = (SELECT MAX(staff_clock_id) FROM clock_in_out_staff WHERE staff_id = ?)";
        return jdbc.queryForList(sql, Long.class, getStaffId(email).get(0));
    }

}
