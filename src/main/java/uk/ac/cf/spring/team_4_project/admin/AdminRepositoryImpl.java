package uk.ac.cf.spring.team_4_project.admin;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class AdminRepositoryImpl implements AdminRepository {
    private final JdbcTemplate jdbc;
    private RowMapper<Admin> staffMapper;
    public AdminRepositoryImpl(JdbcTemplate aJdbc) {
        this.jdbc = aJdbc;
        setStaffMapper();
    }

    private void setStaffMapper() {
        staffMapper = (rs, i) -> new Admin(
                rs.getString("firstName"),
                rs.getString("lastName"),
                rs.getString("email"),
                rs.getLong("site")
        );
    }
    @Override
    public void save(Admin aStaff) { //function is called when data is saved
       insert(aStaff);
    }
    private void insert(Admin aStaff) { //insterts data into the database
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


