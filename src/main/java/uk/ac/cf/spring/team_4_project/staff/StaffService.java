package uk.ac.cf.spring.team_4_project.staff;


import java.util.List;
import java.util.Map;

public interface StaffService {
    void save(Staff CreateStaff);
    // This is to get the site_id and names for the staff QR code and page
    List<Byte> getSiteIDForQR(String email);
    List<Map<String, Object>> getStaffNames(String email);
}
