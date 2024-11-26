package uk.ac.cf.spring.team_4_project.employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private final EmployeeRepository staffRepository;

    @Autowired
    public EmployeeService(EmployeeRepository staffRepository) {
        this.staffRepository = staffRepository;
    }
    public Boolean staffExists(String email){
        return staffRepository.ifEmployeeExists(email);
    }
}
