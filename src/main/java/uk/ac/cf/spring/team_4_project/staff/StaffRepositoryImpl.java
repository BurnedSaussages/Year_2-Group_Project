package uk.ac.cf.spring.team_4_project.staff;

import org.bytedeco.opencv.presets.opencv_core;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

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
    public boolean isAdmin(String email){
        String sql = "SELECT COUNT(*) FROM staff WHERE email = ? AND role = 'ROLE_ADMIN'";
        Integer count = jdbc.queryForObject(sql, Integer.class, email);
        return count > 0;
    }
    @Override
    public void save(Staff aStaff) { //function is called when data is saved
        insert(aStaff);
    }
    private void insert(Staff aStaff) { //insterts data into the database
        String staffInsertSQL =
                "insert into staff " +
                        "(firstname,surname,site_id,email)" +
                        " values (?,?,?,?)";
        jdbc.update(staffInsertSQL,
                aStaff.getFirstname(),
                aStaff.getSurname(),
                aStaff.getSite_id(),
                aStaff.getEmail()
        );
    }
}
