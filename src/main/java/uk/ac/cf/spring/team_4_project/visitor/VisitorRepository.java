package uk.ac.cf.spring.team_4_project.visitor;

import java.util.Collection;
import java.util.List;

public interface VisitorRepository {
    void addVisitor(VisitorDetails visitor);
    List getSites();
    // code for if client wants visitors to be able to pick staff members
//    List getStaff(Long id);
    List getCountVisitors();
    Boolean CheckEmailExists(String email);
    List getToken(VisitorDetails visitor);
}
