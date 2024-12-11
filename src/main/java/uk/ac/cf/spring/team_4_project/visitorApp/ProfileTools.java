package uk.ac.cf.spring.team_4_project.visitorApp;

import java.util.List;
import java.util.Map;

public interface ProfileTools {
    List<Profile> getProfiles(int staffID);

    Profile getProfileById(int ID, List<Profile> profiles);

    void deleteProfile(int visitorID);

    void acceptProfile(int visitorID);

    int countUnauthVisitors(int staffID);

    void executeSql(String sql);

    int sqlReturnInt(String sql);

    String getLocationName(int siteID);
}
