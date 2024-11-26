package uk.ac.cf.spring.team_4_project.employee;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Employee {
    private Long staffId;
    private String firstname;
    private String surname;
    private Long siteId;
    private String email;
    private String role;
}
