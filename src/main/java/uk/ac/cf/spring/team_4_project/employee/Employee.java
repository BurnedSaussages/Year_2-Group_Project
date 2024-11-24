package uk.ac.cf.spring.team_4_project;

public class Employee {
    private String emplFirstName;
    private String emplLastName;
    private String emplEmail;
    private Long site;
    public Employee(String firstName, String lastName, String email, Long site ) {
        this.emplFirstName = firstName;
        this.emplLastName = lastName;
        this.emplEmail = email;
        this.site = site;
    }



}
