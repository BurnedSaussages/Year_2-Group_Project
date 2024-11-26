package uk.ac.cf.spring.team_4_project.visitor;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class VisitorRepositoryImpl implements VisitorRepository {
    private JdbcTemplate jdbc;
    private RowMapper<VisitorDetails> visitorDetailsRowMapper;

    public VisitorRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        setVisitorDetailsRowMapper();
    }

    private void setVisitorDetailsRowMapper() {
        visitorDetailsRowMapper = (rs, rowNum) ->  new VisitorDetails(
                rs.getString("firstname"),
                rs.getString("surname"),
                rs.getString("email"),
                rs.getString("organisation"),
                rs.getString("token"),
                rs.getTimestamp("start_time").toLocalDateTime(),
                rs.getTimestamp("end_time").toLocalDateTime(),
                rs.getLong("staff_id"),
                rs.getLong("site_id"));
    }

    public void addVisitor(VisitorDetails visitor) {
        String sql = "INSERT INTO visitors" + "(firstname, surname, email, organisation, token, start_time, end_time, staff_id, site_id)" +
                "VALUES(?,?,?,?,?,?,?,?,?)";
        jdbc.update(sql,
                visitor.getFirstname(),
                visitor.getSurname(),
                visitor.getEmail(),
                visitor.getOrganisation(),
                visitor.getToken(),
                visitor.getStart_time(),
                visitor.getEnd_time(),
                visitor.getStaff_id(),
                visitor.getSite_id());
    }
}
