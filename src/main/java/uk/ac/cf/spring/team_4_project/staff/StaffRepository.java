package uk.ac.cf.spring.team_4_project.staff;

import java.util.List;

public interface StaffRepository {
    boolean ifStaffExists(String email);
}
