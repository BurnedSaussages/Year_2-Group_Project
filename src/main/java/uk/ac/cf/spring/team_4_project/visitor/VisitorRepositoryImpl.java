package uk.ac.cf.spring.team_4_project.visitor;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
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
                rs.getLong("site_id"));
    }
    public void addVisitor(VisitorDetails visitor) {
        String sql = "INSERT INTO visitors" + "(firstname, surname, email, organisation, token, start_time, end_time, site_id)" +
                "VALUES(?,?,?,?,?,?,?,?)";
        jdbc.update(sql,
                visitor.getFirstname(),
                visitor.getSurname(),
                visitor.getEmail(),
                visitor.getOrganisation(),
                visitor.getToken(),
                visitor.getStart_time(),
                visitor.getEnd_time(),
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

//    public List<Map<String, Object>> getVisitorDetails()

    // USED FOR CHECK-IN-OUT

    public List getCountVisitors() {
        String sql = "SELECT COUNT(*) FROM visitors";
        return jdbc.queryForList(sql, String.class);
    }

    public Map getUserInfo(String email){
        String sql = "SELECT firstname, surname, organisation, start_time, end_time, site_id FROM visitors WHERE email = ?";
        return jdbc.queryForMap(sql, email);
    }
    public List<String> getToken(String email) {
        String sql = "SELECT token FROM visitors WHERE email = ?";
        return jdbc.queryForList(sql, String.class, email);
    }
    public List<Long> getVisitorId(String email) {
        String sql = "SELECT visitor_id FROM visitors WHERE email = ?";
        return jdbc.queryForList(sql, Long.class, email);
    }
    public List<Integer> getVisitorAuthorisation(String email) {
        String sql = "SELECT authorisation FROM VISITORS WHERE email = ?";
        return jdbc.queryForList(sql, Integer.class, email);
    }
    public List<Long> isVisitorInClockTable(String email) {
        String sql = "SELECT COUNT(*) FROM clock_in_out_visitor WHERE visitor_id = ?";
        return jdbc.queryForList(sql, Long.class, getVisitorId(email).get(0));
    }
    public void clockInVisitor(String email, LocalDateTime request_time) {
        String sql = "INSERT INTO clock_in_out_visitor" + "(visitor_id, clock_in_time)" + "VALUES(?,?)";
        jdbc.update(sql,
                getVisitorId(email).get(0),
                request_time);
    }
    public List<Object> latestVisitorClockEntry(String email) {
        String sql = "SELECT clock_out_time FROM clock_in_out_visitor " +
                "WHERE visitor_clock_id = (SELECT MAX(visitor_clock_id) FROM clock_in_out_visitor WHERE visitor_id = ?)";
        return jdbc.queryForList(sql, Object.class, getVisitorId(email).get(0));
    }
    public void clockOutVisitor(String email, LocalDateTime request_time) {
        String sql = "UPDATE clock_in_out_visitor SET clock_out_time = ? WHERE visitor_clock_id = ?";
        jdbc.update(sql,
                request_time,
                getLatestVisitorEntryId(email).get(0));
    }
    public List<Long> getLatestVisitorEntryId(String email) {
        String sql = "SELECT visitor_clock_id FROM clock_in_out_visitor " +
                "WHERE visitor_clock_id = (SELECT MAX(visitor_clock_id) FROM clock_in_out_visitor WHERE visitor_id = ?)";
        return jdbc.queryForList(sql, Long.class, getVisitorId(email).get(0));
    }
}
