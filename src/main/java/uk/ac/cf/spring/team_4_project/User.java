package uk.ac.cf.spring.team_4_project;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    private String name;
    private String role;
    private int staffID;
    private int siteID;
}

