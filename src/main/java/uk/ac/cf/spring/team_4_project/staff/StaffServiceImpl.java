package uk.ac.cf.spring.team_4_project.staff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StaffServiceImpl implements StaffService{
    private final StaffRepository staffRepository;
    @Autowired
    public StaffServiceImpl(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }
    public boolean checkStaff(String email){
        return staffRepository.ifStaffExists(email);
    }
    public boolean isAdmin(String email){
        return staffRepository.isAdmin(email);
    }
    @Override
    public void save(Staff staff) {
        staffRepository.save(staff);
    }

    // This is to get the site_id for the staff QR code
    public List<Byte> getSiteIDForQR(String email) {
        return staffRepository.getSiteIDForQR(email);
    }
    public List<Map<String, Object>> getStaffNames(String email) {
        return staffRepository.getStaffNames(email);
    }
}
