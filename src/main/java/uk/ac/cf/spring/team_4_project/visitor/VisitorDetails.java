package uk.ac.cf.spring.team_4_project.visitor;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class VisitorDetails {
    // These are all the details for the user and will later be used to populate the visitor table in the database
    private String firstname;
    private String surname;
    private String email;
    @NotEmpty(message = "Organisation must not be empty")
    private String organisation;
    private String token; // not sure what to do about this yet - how to implement, as it will be used for the qr code
    @Future(message = "Cannot set a time in the past")
    @NotNull(message = "Must choose a date to continue")
    private LocalDateTime start_time;
    @Future(message = "Cannot set a time in the past")
    @NotNull(message = "Must choose a date to continue")
    private LocalDateTime end_time;
    private Long staff_id;
    @Min(value = 1, message = "invalid location submitted")
    private Long site_id;

    // used method overloading here to set the names, as with gmail, a user doesn't always need to input their surname
    public VisitorDetails() {
        this("", "", "", "", "", LocalDateTime.now(), LocalDateTime.now(), 1L, 0L);
    }
    public void setInitDetails(String firstname, String surname, String email) {
        this.firstname = firstname;
        this.surname = surname;
        this.email = email;
    }

    public void setInitDetails(String firstname, String email) {
        this.firstname = firstname;
        this.email = email;
    }
}
