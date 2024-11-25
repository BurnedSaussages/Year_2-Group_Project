package uk.ac.cf.spring.team_4_project;

import java.util.List;

public interface ProfileTools {
    List<Profile> getProfiles();

    Profile getProfileById(int ID, List<Profile> profiles);

    void deleteProfile(int visitorID);

    void acceptProfile(int staffID, int visitorID);

    int countUnauthVisitors();

    void executeSql(String sql);

    int sqlReturnInt(String sql, Object args);
}
