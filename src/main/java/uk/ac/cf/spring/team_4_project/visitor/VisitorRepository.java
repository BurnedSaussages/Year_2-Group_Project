package uk.ac.cf.spring.team_4_project.visitor;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface VisitorRepository {
    void addVisitor(VisitorDetails visitor);
    List getSites();
    List getCountVisitors();
    Boolean CheckEmailExists(String email);
    List getToken(VisitorDetails visitor);

    // This block: Used for ClockInOut - visitors
    List<String> getToken(String email);
    List<Long> isVisitorInClockTable(String email);
    void clockInVisitor(String email, LocalDateTime request_time);
    List<Object> latestVisitorClockEntry(String email);
    void clockOutVisitor(String email, LocalDateTime request_time);
    List<Integer> getVisitorAuthorisation(String email);
    // This block: Used for ClockInOut - visitors

    Map getUserInfo(VisitorDetails visitor);
}
