package uk.ac.cf.spring.team_4_project.site;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Site {
    private String location_name;
    public Site(){this("");}
}
