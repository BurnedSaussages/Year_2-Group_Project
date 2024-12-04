package uk.ac.cf.spring.team_4_project.visitor;

import java.util.List;
import java.util.Map;

public interface VisitorRepository {
    void addVisitor(VisitorDetails visitor);
    List getSites();
    // code for if client wants visitors to be able to pick staff members
//    List getStaff(Long id);
    List getCountVisitors();

    Map getUserInfo(VisitorDetails visitor);
}
