package uk.ac.cf.spring.team_4_project.employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class StaffRepositoryImpl implements StaffRepository{
    private final JdbcTemplate jdbc;
    private RowMapper<Staff> staffMapper;
    public StaffRepositoryImpl(JdbcTemplate aJdbc) {
        this.jdbc = aJdbc;
        setStaffMapper();
    }

    private void setStaffMapper() {
        staffMapper = (rs, i) -> new Staff(
                rs.getString("firstName"),
                rs.getString("lastName"),
                rs.getString("email"),
                rs.getLong("site")
        );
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
                aStaff.getFirstName(),
                aStaff.getLastName(),
                aStaff.getSite(),
                aStaff.getEmail()
        );
    }
}


