package uk.ac.cf.spring.team_4_project.employee;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {
    private final JdbcTemplate jdbc;

    private RowMapper<Employee> staffMapper;

    public EmployeeRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        setStaffMapper();
    }

    private void setStaffMapper() {
        staffMapper = (rs, rowNum) -> new Employee(
                rs.getLong("staff_id"),
                rs.getString("firstname"),
                rs.getString("surname"),
                rs.getLong("site_id"),
                rs.getString("email"),
                rs.getString("role")
        );
    }
    @Override
    public boolean ifEmployeeExists(String email) {
        String sql = "SELECT COUNT(*) FROM staff WHERE email = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, email);
        return count > 0;
    }
}
