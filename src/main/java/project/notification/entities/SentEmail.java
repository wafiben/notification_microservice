package project.notification.entities;

public class SentEmail {
    private final String to;
    private final String subject;
    private final String body;

    public SentEmail(String to, String subject, String body) {
        this.to = to;
        this.subject = subject;
        this.body = body;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }
}
