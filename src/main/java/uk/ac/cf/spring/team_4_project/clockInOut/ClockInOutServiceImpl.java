package uk.ac.cf.spring.team_4_project.clockInOut;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;
import uk.ac.cf.spring.team_4_project.staff.StaffRepository;
import uk.ac.cf.spring.team_4_project.visitor.VisitorRepository;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ClockInOutServiceImpl implements ClockInOutService{

    private final VisitorRepository visitorRepository;
    private final StaffRepository staffRepository;

    // Method that returns a boolean for whether the string passed in is a valid email
    public Boolean emailValidationOWASPRegex(String email) {
        String regexPattern = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"; // Link for where I found the OWASP regex validation https://www.baeldung.com/java-email-validation-regex
        return email.matches(regexPattern);
    }

    public String clockControl(String qr_val) {
        // This splits the 'qr_val' based on the delimiter: '//'
        String[] qr_details = qr_val.split("//");
        // If the email is deemed valid by the above method, this block is executed
        if (emailValidationOWASPRegex(qr_details[1]).equals(true)){
            if (qr_details.length == 3) {
                // These if statements will check whether the first part of the split 'qr_val' is a valid value or not
                if (qr_details[0].equals("visitors")) {
                    // Try block to try and add a visitor or not - if out of bounds exception is caught, bad credentials is returned in order to throw an 'IOException'
                    try {
                        String successVisitorClock = VisitorCheckInOut(qr_details[1], qr_val, LocalDateTime.now());
                        // If any of these values are returned, bad credentials will cause an 'IOException' to be thrown for the 'CameraController' to catch
                        if (successVisitorClock.equals("bad token") || successVisitorClock.equals("not authorised")) {
                            System.out.println("5");
                            return "bad credentials"; // can change later to get custom errors
                        }
                    } catch (IndexOutOfBoundsException e) {
                        return "bad credentials"; // can change later to get custom errors
                    }
                } else if (qr_details[0].equals("staff")) {
                    try {
                        String successStaffClock = StaffCheckInOut(qr_details[1], qr_val, LocalDateTime.now());
                        if (successStaffClock.equals("bad token")) {
                            return "bad credentials"; // can change later to get custom errors
                        }
                    } catch (IndexOutOfBoundsException e) {
                        return "bad credentials"; // can change later to get custom errors
                    }
                } else {
                    // This is printed out to the output stream to indicate that the first part of the 'qr_val' is wrong
                    System.out.println("Invalid qr - sub");
                    return "bad credentials"; // can change later to get custom errors
                }
            } else {
                // This is printed out to the output stream to indicate that the whole of the 'qr_val' is wrong - to do with its length
                System.out.println("Incorrect format for qr - total");
                return "bad credentials"; // can change later to get custom errors
            }
        } else {
            // This is printed out to the output stream to indicate that the email is invalid based on the boolean returned by the method above
            System.out.println("Bad email");
            return "bad credentials"; // can change later to get custom errors
        }
        return "success";
    }

    // This is the method called to check in visitors
    public String VisitorCheckInOut(String email, String qr_val, LocalDateTime request_time) {
        // This is so that methods within the HashDetails class can be used in the method
        HashDetails hashDetails = new HashDetails();
        // This checks whether the visitor is authorised and if not, if block will return errors which bubble up to return 'bad credentials' - if email is wrong, 'IOException' will still be thrown and nothing will be added to the database
        List<Integer> raw_authorisation = visitorRepository.getVisitorAuthorisation(email);
        if (raw_authorisation.get(0) == 0) {
            System.out.println("Not authorised");
            return "not authorised";
        }
        // This returns the token for the user in a list
        List<String> raw_token = visitorRepository.getToken(email);
        // This uses an overloaded method in 'HashDetails' to check if the qr_val matches the hashed token
        boolean token_match = hashDetails.hashChecker(raw_token.get(0), qr_val);
        // If block for when the tokens match
        if (token_match) {
            // This calls the 'isVisitorInClockTable' method below and checks whether the count returned is greater than 0 - if in the table, there are multiple rows for this visitor
            if (isVisitorInClockTable(email).get(0) > 0) {
                // This will check whether in the latest entry, the checkout value was 'null'
                if (visitorRepository.latestVisitorClockEntry(email).get(0) == null) {
                    // This will clock out the user by updating the row with the current time
                    visitorRepository.clockOutVisitor(email, request_time);
                    System.out.println("Complete");
                } else {
                    // This will clock in the visitor if the column was not null
                    visitorRepository.clockInVisitor(email, request_time);
                    System.out.println("Complete");
                }
            } else {
                // This will clock in the visitor if there are no cases of them in the table
                visitorRepository.clockInVisitor(email, request_time);
                System.out.println("Complete");
            }
            return "success";
        } else {
            // This is if the token doesn't match the qr_val and will bubble up to return 'bad credentials'
            System.out.println("Token doesn't match");
            return "bad token";
        }
    }

    public String StaffCheckInOut(String email, String qr_val, LocalDateTime request_time) {
        // This is so that methods within the HashDetails class can be used in the method
        HashDetails hashDetails = new HashDetails();
        // This returns the token for the staff member in a list
        List<String> raw_token = staffRepository.getToken(email);
        // This uses an overloaded method in 'HashDetails' to check if the qr_val matches the hashed token
        boolean token_match = hashDetails.hashChecker(raw_token.get(0), qr_val);
        // If block for when the tokens match
        if (token_match) {
            // This calls the 'isStaffInClockTable' method below and checks whether the count returned is greater than 0 - if in the table, there are multiple rows for this staff member
            if (isStaffInClockTable(email).get(0) > 0) {
                // This will check whether in the latest entry, the checkout value was 'null'
                if (staffRepository.latestStaffClockEntry(email).get(0) == null) {
                    // This will clock out the user by updating the row with the current time
                    staffRepository.clockOutStaff(email, request_time);
                    System.out.println("Complete");
                } else {
                    // This will clock in the visitor if the column was not null
                    staffRepository.clockInStaff(email, request_time);
                    System.out.println("Complete");
                }
            } else {
                // This will clock in the visitor if there are no cases of them in the table
                staffRepository.clockInStaff(email, request_time);
                System.out.println("Complete");
            }
            return "success";
        } else {
            // This is if the token doesn't match the qr_val and will bubble up to return 'bad credentials'
            System.out.println("Token doesn't match");
            return "bad token";
        }
    }

    // This is the method that makes a call to the visitor repository to return a list of times the visitor has appeared in the table
    public List<Long> isVisitorInClockTable(String email) {
        List<Long> visitor_appearance_count = visitorRepository.isVisitorInClockTable(email);
        return visitor_appearance_count;
    }
    // This is the method that makes a call to the visitor repository to return a list of times the visitor has appeared in the table
    public List<Long> isStaffInClockTable(String email) {
        List<Long> staff_appearance_count = staffRepository.isStaffInClockTable(email);
        return staff_appearance_count;
    }
}
