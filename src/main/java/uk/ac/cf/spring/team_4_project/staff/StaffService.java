package uk.ac.cf.spring.team_4_project.staff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StaffService {
    private final StaffRepository staffRepository;

    @Autowired
    public StaffService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }
    public Boolean staffExists(String email){
        return staffRepository.ifStaffExists(email);
    }
}
