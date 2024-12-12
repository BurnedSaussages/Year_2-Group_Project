package uk.ac.cf.spring.team_4_project.visitor;

import uk.ac.cf.spring.team_4_project.hashing.HashDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface VisitorService {
    // This will set values for the visitor when they first authenticate - name(s) and email address
    void addInitDetails(VisitorDetails visitor, String name, String email);
    void addVisitor(VisitorDetails visitor);
    Boolean CheckEmail(String email);
    List getSites();
    // code for if client wants visitors to be able to pick staff members
    //    List getStaff(Long id);
    String getHashedToken(HashDetails hashDetails, String email, LocalDateTime start_time, LocalDateTime end_time);

    List<Integer> getVisitorAuthorisation(String email);
    Map getUserInfo(String email);
}
