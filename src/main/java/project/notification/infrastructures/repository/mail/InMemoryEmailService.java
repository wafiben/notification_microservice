package project.notification.infrastructures.repository.mail;

import project.notification.entities.SentEmail;
import project.notification.interfaces.EmailService;

import java.util.ArrayList;
import java.util.List;

public class InMemoryEmailService implements EmailService {
    private final List<SentEmail> sentEmails = new ArrayList<>();

    public void sendRegistrationEmail(String email, String subject, String body) {
        sentEmails.add(new SentEmail(email, subject, body));
    }

    public List<SentEmail> getSentEmails() {
        return sentEmails;
    }

    public void clear() {
        sentEmails.clear();
    }
}
