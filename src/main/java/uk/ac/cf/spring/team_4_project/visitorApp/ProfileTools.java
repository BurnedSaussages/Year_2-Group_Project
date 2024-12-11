package uk.ac.cf.spring.team_4_project.visitorApp;

import java.util.List;
import java.util.Map;

public interface ProfileTools {
    List<Profile> getProfiles(int siteID);

    Profile getProfileById(int ID, List<Profile> profiles);

    void deleteProfile(int visitorID);

    void acceptProfile(int visitorID);

    int countUnauthVisitors(int siteID);

    String getLastID();

    String getLocationName(int siteID);
}
