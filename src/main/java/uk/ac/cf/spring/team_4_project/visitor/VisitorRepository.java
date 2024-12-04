package uk.ac.cf.spring.team_4_project.visitor;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface VisitorRepository {
    void addVisitor(VisitorDetails visitor);
    List getSites();
    // code for if client wants visitors to be able to pick staff members
//    List getStaff(Long id);
    List getCountVisitors();
    List getToken(VisitorDetails visitor);
    List<String> getToken(String email);
//    List<Long> getVisitorId(String email);
    List<Long> isVisitorInClockTable(String email);
    void clockInVisitor(String email, LocalDateTime request_time);
    List<Object> latestVisitorClockEntry(String email);
    void clockOutVisitor(String email, LocalDateTime request_time);
    List<Integer> getVisitorAuthorisation(String email);
}
