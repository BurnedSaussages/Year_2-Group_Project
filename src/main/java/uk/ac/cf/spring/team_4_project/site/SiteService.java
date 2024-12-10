package uk.ac.cf.spring.team_4_project.site;

import org.springframework.stereotype.Service;

@Service
public interface SiteService {
    boolean site_exists(String location_name);
    void create_site(Site new_site);
}
