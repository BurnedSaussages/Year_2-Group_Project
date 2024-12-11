package uk.ac.cf.spring.team_4_project.visitor.emailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.team_4_project.qr.QrCode;
import uk.ac.cf.spring.team_4_project.visitor.VisitorDetails;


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
        helper.setSubject("Access Request");
        helper.setText("Hello " + firstname + ",\n\nYour request for access has been submitted and is now being processed by our staff.\n\nMany Thanks,\n\nWales And Western Utilities");

        // Send the email
        javaMailSender.send(message);
    }

    public void sendAcceptanceEmail(String email, String name, String token) throws Exception {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        byte[] qr = QrCode.getQRCodeImage(token, 250, 250);
        ByteArrayDataSource dataSource = new ByteArrayDataSource(qr, "image/png");

        // Set up email details
        helper.setTo(email);
        helper.setSubject("Access Allowed");
        helper.setText("Hello " + name + ",\n\nYour request for access has been approved.\n\nMany Thanks,\n\nWales And Western Utilities");

        helper.addAttachment(name + "qrCode.png", dataSource);

        // Send the email
        javaMailSender.send(message);
    }
}
