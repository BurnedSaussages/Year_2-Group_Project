package uk.ac.cf.spring.team_4_project.visitor.emailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

//import javax.mail.MessagingException;
//import javax.mail.internet.MimeMessage;

@Service
public class EmailService {

    private final JavaMailSender javaMailSender;

    // Constructor injection for JavaMailSender
    public EmailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void sendApprovalEmail(String toEmail, String name, String surname) throws MessagingException {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        // Set up email details
        helper.setTo(toEmail);
        helper.setSubject("Your Account Has Been Approved");
        helper.setText("Hello " + name + ",\n\nYour visitor account has been successfully approved. You can now access the site.\n\nBest regards,\nThe Team");

        // Send the email
        javaMailSender.send(message);
    }
}
