package uk.ac.cf.spring.team_4_project.staff;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Staff {
    private String firstname;
    private String surname;
    private String email;
    private String token;
    private Long site_id;
    public Staff() {
        this("", "", "", "", 0L);
    }
}
