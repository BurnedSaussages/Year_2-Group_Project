package uk.ac.cf.spring.team_4_project.staff;


import java.time.LocalDateTime;
import java.util.List;

public interface StaffRepository {
    boolean ifStaffExists(String email);
    boolean isAdmin(String email);
    void save(Staff CreateStaff);

    // This block: Used for ClockInOut - visitors
    List<String> getToken(String email);
    List<Long> isStaffInClockTable(String email);
    void clockInStaff(String email, LocalDateTime request_time);
    List<Object> latestStaffClockEntry(String email);
    void clockOutStaff(String email, LocalDateTime request_time);
    // This block: Used for ClockInOut - visitors
}
