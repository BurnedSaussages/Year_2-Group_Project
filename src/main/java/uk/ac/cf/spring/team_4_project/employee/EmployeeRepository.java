package uk.ac.cf.spring.team_4_project.employee;

public interface EmployeeRepository {
    boolean ifEmployeeExists(String email);
}
