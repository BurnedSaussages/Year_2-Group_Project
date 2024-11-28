package uk.ac.cf.spring.team_4_project.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {
    private final AdminRepository staffRepository;
    @Autowired
    public AdminServiceImpl(AdminRepository staffRepository){
        this.staffRepository = staffRepository;
    }
    @Override
    public void save(Admin staff) {
        staffRepository.save(staff);
    }
}
