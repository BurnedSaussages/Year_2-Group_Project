package uk.ac.cf.spring.team_4_project.site;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SiteService {
    boolean site_exists(String location_name);
    void create_site(Site new_site);
    void delete_site(String locationName);
    void edit_site(String oldLocationName, String newLocationName);
    List<Site> get_sites();

    Site findSite(String locationName);
}
