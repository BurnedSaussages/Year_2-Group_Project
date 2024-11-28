package uk.ac.cf.spring.team_4_project.employee;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Staff {
    private String FirstName;
    private String LastName;
    private String Email;
    private Long site;

    public Staff() {
        this("", "", "", 0L);
    }
}
