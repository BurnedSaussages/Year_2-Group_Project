package uk.ac.cf.spring.team_4_project.admin;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Admin {
    private String FirstName;
    private String LastName;
    private String Email;
    private Long site;

    public Admin() {
        this("", "", "", 0L);
    }
}
