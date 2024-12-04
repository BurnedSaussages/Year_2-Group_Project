package uk.ac.cf.spring.team_4_project.visitor;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    public List getSites() {
        String sql = "SELECT * FROM site";
        List<Map<String, Object>> sites = jdbc.queryForList(sql);
        return sites.stream().map(site -> List.of(site.get("site_id"), site.get("location_name")))
                .collect(Collectors.toList());
    }
    public Boolean CheckEmailExists(String email){
        String sql = "SELECT COUNT(*) FROM visitors WHERE email = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, email);
        return count > 0;
    }
    public List getToken(VisitorDetails visitor){
        String email = visitor.getEmail();
        String sql = "SELECT token FROM visitors WHERE email=\"%s\"".formatted(email);
        return jdbc.queryForList(sql);
    }
    // code for if client wants visitors to be able to pick staff members
//    public List getStaff(Long id) {
//        String sql = "SELECT CONCAT(firstname, ' ', surname) AS 'name' FROM staff WHERE site_id = ?";
//        return jdbc.queryForList(sql, String.class, id);
//    }
    public List getCountVisitors() {
        String sql = "SELECT COUNT(*) FROM visitors";
        return jdbc.queryForList(sql, String.class);
    }
}
