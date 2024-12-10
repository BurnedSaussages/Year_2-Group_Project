package uk.ac.cf.spring.team_4_project.site;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

@Data
@AllArgsConstructor
public class Site {

    @Pattern(regexp="^[a-zA-Z0-9_ ]*$", message = "Only letters and numbers can be used.")
    @NotEmpty(message="Location name cannot be empty.")
    private String location_name;
    public Site(){this("");}
}
