package uk.ac.cf.spring.team_4_project.site;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SiteServiceImpl implements SiteService{
    private final SiteRepository siteRepository;

    @Autowired
    public SiteServiceImpl(SiteRepository siteRepository) {
        this.siteRepository = siteRepository;
    }

    public boolean site_exists(String location_name){return siteRepository.site_exists(location_name);}

    @Override
    public void create_site(Site new_site){
        siteRepository.create_site(new_site);
    }

    @Override
    public void delete_site(String locationName){siteRepository.deleteSite(locationName);}
    @Override
    public void edit_site(String oldLocationName,String newLocationName){siteRepository.updateSite(oldLocationName, newLocationName);}
    @Override
    public List<Site> get_sites(){return siteRepository.listAllSites();}
    @Override
    public Site findSite(String locationName){return siteRepository.getSite(locationName);}
}
