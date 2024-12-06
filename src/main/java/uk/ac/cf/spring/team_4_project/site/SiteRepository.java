package uk.ac.cf.spring.team_4_project.site;

public interface SiteRepository {
    boolean site_exists(String location_name);
    void create_site(Site new_site);
}
