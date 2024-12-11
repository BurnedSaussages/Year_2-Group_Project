package uk.ac.cf.spring.team_4_project.clockInOut;

public class QRException extends Exception {
    public QRException() {
        super("QR code does not match token for corresponding row in database table");
    }
}
