package uk.ac.cf.spring.team_4_project.staff;


public interface StaffRepository {
    boolean ifStaffExists(String email);
    boolean isAdmin(String email);
    void save(Staff CreateStaff);
}
