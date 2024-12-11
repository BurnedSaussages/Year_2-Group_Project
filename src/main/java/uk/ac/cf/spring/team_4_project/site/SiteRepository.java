package uk.ac.cf.spring.team_4_project.site;

import java.util.List;

public interface SiteRepository {
    boolean site_exists(String location_name);
    void create_site(Site new_site);

    List check_site_count();
    void deleteSite(String locationName);
    List<Site> listAllSites();
    void updateSite(String oldLocationName, String newLocationName);
    Site getSite(String locationName);
}
