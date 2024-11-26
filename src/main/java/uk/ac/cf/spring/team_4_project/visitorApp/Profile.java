package uk.ac.cf.spring.team_4_project.visitorApp;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Profile {
    private int visitorID;
    private String name;
    private String company;
    private String email;

    public Profile() {
        this(0, "Name", "Company", "Email");
    }
}

