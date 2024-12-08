package uk.ac.cf.spring.team_4_project.visitor.emailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;


@Service
public class EmailService {

    private final JavaMailSender javaMailSender;

    // Constructor injection for JavaMailSender
    public EmailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void sendApprovalEmail(String toEmail, String firstname) throws MessagingException {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        // Set up email details
        helper.setTo(toEmail);
        helper.setSubject("Your Account Has Been reqeusted");
        helper.setText("Hello " + firstname + ",\n\nYour visitor account has been successfully sent for request and pending approval.\n\nMany Thanks,\n\nWales And Western Utilities");

        // Send the email
        javaMailSender.send(message);
    }
}
