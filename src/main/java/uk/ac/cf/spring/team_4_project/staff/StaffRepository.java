package uk.ac.cf.spring.team_4_project.staff;

import uk.ac.cf.spring.team_4_project.admin.Admin;

public interface StaffRepository {
    boolean ifStaffExists(String email);
    void save(Staff CreateStaff);
}
