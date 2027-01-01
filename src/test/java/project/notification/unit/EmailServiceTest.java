package project.notification.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.notification.repository.mail.InMemoryEmailService;

import static org.junit.jupiter.api.Assertions.*;

public class EmailServiceTest {

    private InMemoryEmailService emailService;

    @BeforeEach
    void setUp() {
        emailService = new InMemoryEmailService();
    }

    @Test
    void testSendRegistrationEmail() {
        // Arrange
        String email = "test@example.com";
        String subject = "Welcome!";
        String body = "Thank you for registering!";

        // Act
        emailService.sendRegistrationEmail(email, subject, body);

        // Assert
        assertEquals(1, emailService.getSentEmails().size());
    }

    @Test
    void testSendMultipleEmails() {
        // Arrange & Act
        emailService.sendRegistrationEmail("user1@example.com", "Welcome!", "Hi User 1");
        emailService.sendRegistrationEmail("user2@example.com", "Welcome!", "Hi User 2");

        // Assert
        assertEquals(2, emailService.getSentEmails().size());
        assertEquals("user1@example.com", emailService.getSentEmails().get(0).getTo());
        assertEquals("user2@example.com", emailService.getSentEmails().get(1).getTo());
    }
}
