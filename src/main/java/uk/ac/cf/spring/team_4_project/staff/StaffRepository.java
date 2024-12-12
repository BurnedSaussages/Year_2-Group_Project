package uk.ac.cf.spring.team_4_project.staff;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface StaffRepository {
    boolean ifStaffExists(String email);
    boolean isAdmin(String email);
    void save(Staff CreateStaff);

    // This is used for ClockInOut - staff
    List<String> getToken(String email);
    List<Long> isStaffInClockTable(String email);
    void clockInStaff(String email, LocalDateTime request_time);
    List<Object> latestStaffClockEntry(String email);
    void clockOutStaff(String email, LocalDateTime request_time);

    // This is used to get the site_id for the staff QR code
    List<Byte> getSiteIDForQR(String email);
    List<Map<String, Object>> getStaffNames(String email);
    List check_staff_count();
}
