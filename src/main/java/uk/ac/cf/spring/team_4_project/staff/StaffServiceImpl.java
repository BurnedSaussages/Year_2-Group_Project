package uk.ac.cf.spring.team_4_project.staff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
