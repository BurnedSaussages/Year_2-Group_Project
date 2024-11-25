package uk.ac.cf.spring.team_4_project.staff;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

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
                rs.getLong("staff_id"),
                rs.getString("firstname"),
                rs.getString("surname"),
                rs.getLong("site_id"),
                rs.getString("email"),
                rs.getString("role")
        );
    }
    @Override
    public boolean ifStaffExists(String email) {
        String sql = "SELECT COUNT(*) FROM staff WHERE email = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, email);
        return count > 0;
    }
}
