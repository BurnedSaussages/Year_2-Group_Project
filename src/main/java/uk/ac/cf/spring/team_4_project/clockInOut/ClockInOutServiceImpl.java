package uk.ac.cf.spring.team_4_project.clockInOut;

import lombok.RequiredArgsConstructor;
import net.bytebuddy.asm.Advice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;
import uk.ac.cf.spring.team_4_project.staff.Staff;
import uk.ac.cf.spring.team_4_project.staff.StaffRepository;
import uk.ac.cf.spring.team_4_project.visitor.VisitorRepository;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ClockInOutServiceImpl implements ClockInOutService{

    private final VisitorRepository visitorRepository;
    private final StaffRepository staffRepository;

    public void clockControl(String qr_val) {
        System.out.println(qr_val);
        String[] qr_details = qr_val.split("//");
        if (qr_details.length == 3) {
            if (qr_details[0].equals("visitors")) {
                System.out.println("use visitors table");
                // add validation to ensure
                VisitorCheckInOut(qr_details[1], qr_val, LocalDateTime.now());
            } else if (qr_details[0].equals("staff")) {
                System.out.println("use staff table");
                StaffCheckInOut(qr_details[1], qr_val, LocalDateTime.now());
            } else {
                System.out.println("invalid qr - sub");
            }
        } else {
            System.out.println("Incorrect format for qr - total");
        }
    }

    public void VisitorCheckInOut(String email, String qr_val, LocalDateTime request_time) {
        HashDetails hashDetails = new HashDetails();
        System.out.println(email);
        List<String> raw_token = visitorRepository.getToken(email);
        System.out.println(raw_token.get(0));
        boolean token_match = hashDetails.hashChecker(raw_token.get(0), qr_val);
        if (token_match) {
            System.out.println("continue to check in/out");
            if (isVisitorInClockTable(email).get(0) > 0) {
                System.out.print("checking if latest entry checkout is null...");
                if (visitorRepository.latestVisitorClockEntry(email).get(0) == null) {
                    System.out.println("null");
                    // add clock out to visitor
                    visitorRepository.clockOutVisitor(email, request_time);
                    System.out.println("complete");
                } else {
                    System.out.println("not null - add new check in");
                    visitorRepository.clockInVisitor(email, request_time);
                }
            } else {
                System.out.println("adding to check in");
                // add to clock in
                visitorRepository.clockInVisitor(email, request_time);
            }
        } else {
            System.out.println("Token doesn't match");
        }
    }

    public void StaffCheckInOut(String email, String qr_val, LocalDateTime request_time) {
        HashDetails hashDetails = new HashDetails();
        System.out.println(email);
        List<String> raw_token = staffRepository.getToken(email);
        System.out.println(raw_token.get(0));
        boolean token_match = hashDetails.hashChecker(raw_token.get(0), qr_val);
        if (token_match) {
            System.out.println("continue to staff check in/out");
            if (isStaffInClockTable(email).get(0) > 0) {
                System.out.print("checking if latest entry checkout is null...");
                if (staffRepository.latestStaffClockEntry(email).get(0) == null) {
                    System.out.println("null");
                    // clock out
                    staffRepository.clockOutStaff(email, request_time);
                    System.out.println("complete");
                } else {
                    // clock in
                    System.out.println("not null - add new check in");
                    staffRepository.clockInStaff(email, request_time);
                }
            } else {
                System.out.println("adding to check in");
                // clock in
                staffRepository.clockInStaff(email, request_time);
            }
        } else {
            System.out.println("Token doesn't match");
        }
    }

    public List<Long> isVisitorInClockTable(String email) {
        List<Long> visitor_appearance_count = visitorRepository.isVisitorInClockTable(email);
        return visitor_appearance_count;
    }
    public List<Long> isStaffInClockTable(String email) {
        List<Long> staff_appearance_count = staffRepository.isStaffInClockTable(email);
        return staff_appearance_count;
    }
}
