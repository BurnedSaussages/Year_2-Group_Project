package uk.ac.cf.spring.team_4_project.clockInOut;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.team_4_project.visitor.VisitorRepository;

import java.util.Arrays;
@RequiredArgsConstructor
@Service
public class ClockInOutServiceImpl implements ClockInOutService{

    private VisitorRepository visitorRepository;

    public void clockControl(String qr_val) {
        System.out.println(qr_val);
        String[] user_type = qr_val.split("//");
        if (user_type.length > 1) {
            if (user_type[0].equals("visitors")) {
                System.out.println("use visitors table");
//                checkInVisitor(qr_val);
            } else if (user_type[0].equals("staff")) {
                System.out.println("use staff table");
            } else {
                System.out.println("invalid qr - sub");
            }
        } else {
            System.out.println("Incorrect format for qr - total");
        }
    }

//    public boolean checkInVisitor(String qr_val) {
//        String token =
//    }
}
