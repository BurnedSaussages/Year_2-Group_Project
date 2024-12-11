package uk.ac.cf.spring.team_4_project.visitorApp;

import jakarta.websocket.OnError;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ProfileToolsImp implements ProfileTools {
    private final JdbcTemplate jdbc;

    public ProfileToolsImp(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Profile> getProfiles(int staffID) {
        String sql = "SELECT visitor_id, CONCAT(firstname, ' ', surname) AS name, organisation, email " +
                "FROM visitors " +
                "WHERE authorisation = 0 AND site_id = (SELECT site_id FROM staff WHERE staff_id = ?)";
        RowMapper<Profile> profileMapper = (rs, rowNum) -> new Profile(
                rs.getInt("visitor_ID"),
                rs.getString("name"),
                rs.getString("organisation"),
                rs.getString("email")
        );
        return jdbc.query(sql, profileMapper, staffID);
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
    public void acceptProfile(int visitorID) {
        String sql = "UPDATE visitors SET authorisation = 1 WHERE visitor_id = ?";
        System.out.println(sql);
        jdbc.update(sql, visitorID);
    }

    @Override
    public int countUnauthVisitors(int staffID) {
        String sql = "SELECT COUNT(*) FROM visitors WHERE authorisation = 0 AND site_id = (select site_id FROM staff WHERE staff_id = ?)";
        return jdbc.queryForObject(sql, Integer.class, staffID);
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
    public String getLocationName(int siteID) {
        String sql = "SELECT location_name FROM site WHERE site_id = ?;";
        return jdbc.queryForObject(sql, String.class, siteID);
    }
    @Override
    public int sqlReturnInt(String sql) {
        try {
            return jdbc.queryForObject(sql, Integer.class);
        } catch (Exception e) {
            System.err.println("Error executing SQL: " + e.getMessage());
            return 2;
        }
    }
}
