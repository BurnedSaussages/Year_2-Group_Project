package uk.ac.cf.spring.team_4_project;

import jakarta.websocket.OnError;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProfileToolsImp implements ProfileTools {
    private final JdbcTemplate jdbc;

    public ProfileToolsImp(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Profile> getProfiles() {
        String sql = "SELECT visitor_id, CONCAT(firstname, ' ', surname) AS name, organisation, email " +
                "FROM visitors " +
                "WHERE authorisation = 0";
        RowMapper<Profile> profileMapper = (rs, rowNum) -> new Profile(
                rs.getInt("visitor_ID"),
                rs.getString("name"),
                rs.getString("organisation"),
                rs.getString("email")
        );
        return jdbc.query(sql, profileMapper);
    }

    @Override
    public Profile getProfileById(int ID, List<Profile> profiles) {
        for (Profile profile : profiles) {
            if (profile.getVisitorID() == ID) {
                return profile;
            }
        }
        return null;
    }
    @Override
    public void deleteProfile(int visitorID) {
        String sql = "DELETE FROM visitors WHERE visitor_id = ?";
        System.out.println(sql);
        jdbc.update(sql, visitorID);
    }

    @Override
    public void acceptProfile(int staffID, int visitorID) {
        String sql = "UPDATE visitors SET authorisation = 1, staff_id = ? WHERE visitor_id = ?";
        System.out.println(sql);
        jdbc.update(sql, staffID, visitorID);
    }

    @Override
    public int countUnauthVisitors() {
        String sql = "SELECT COUNT(*) FROM visitors WHERE authorisation = 0";
        return jdbc.queryForObject(sql, Integer.class);
    }

    @OnError
    public void executeSql(String sql) {
        try {
            jdbc.update(sql);
        } catch (Exception e) {
            System.err.println("Error executing SQL: " + e.getMessage());
        }
    }

    @Override
    public int sqlReturnInt(String sql, Object args) {
        try {
            return jdbc.queryForObject(sql, Integer.class, args);
        } catch (Exception e) {
            System.err.println("Error executing SQL: " + e.getMessage());
            return 2;
        }
    }
}
