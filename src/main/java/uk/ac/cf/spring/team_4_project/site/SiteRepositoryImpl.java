package uk.ac.cf.spring.team_4_project.site;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SiteRepositoryImpl implements SiteRepository{
    private JdbcTemplate jdbc;

    public SiteRepositoryImpl(JdbcTemplate jdbc){
        this.jdbc = jdbc;
    }

    @Override
    public boolean site_exists(String location_name){
        String sql = "SELECT COUNT(*) FROM site WHERE location_name = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, location_name);
        return count > 0;
    }

    @Override
    public void create_site(Site new_site){
        String sql = "INSERT INTO site (location_name) VALUES (?)";
        jdbc.update(sql, new_site.getLocation_name());
    }

    @Override
    public List check_site_count(){
        String sql = "SELECT COUNT(*) FROM site";
        return jdbc.queryForList(sql, String.class);
    }
    @Override
    public void updateSite(String oldLocationName, String newLocationName) {
        String sql = "UPDATE site SET location_name = ? WHERE location_name = ?";
        jdbc.update(sql, newLocationName, oldLocationName);
    }
    @Override
    public void deleteSite(String locationName) {
        String sql = "DELETE FROM site WHERE location_name = ?";
        jdbc.update(sql, locationName);
    }
    @Override
    public List<Site> listAllSites() {
        String sql = "SELECT * FROM site";
        return jdbc.query(sql, (rs, rowNum) -> new Site(rs.getString("location_name")));
    }
    @Override
    public Site getSite(String locationName){
        String sql = "SELECT * FROM site WHERE location_name =?";
        return jdbc.queryForObject(sql, (rs, rowNum) ->
                new Site(rs.getString("location_name")), locationName);
    }
}
