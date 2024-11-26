package uk.ac.cf.spring.team_4_project.visitor;

public interface VisitorService {
    // This will set values for the visitor when they first authenticate - name(s) and email address
    void addInitDetails(VisitorDetails visitor, String name, String email);
    void addVisitor(VisitorDetails visitor);
}
