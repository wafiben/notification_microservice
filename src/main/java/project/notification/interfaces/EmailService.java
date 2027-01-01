package project.notification.interfaces;

public interface EmailService {
    void sendRegistrationEmail(String email, String subject, String body);
}
