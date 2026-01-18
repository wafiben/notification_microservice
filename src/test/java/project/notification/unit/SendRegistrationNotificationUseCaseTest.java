package project.notification.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.event_managment.events.UserRegisteredEvent;
import project.notification.entities.Notification;
import project.notification.entities.SentEmail;
import project.notification.repository.mail.InMemoryEmailService;
import project.notification.repository.notification.InMemoryNotificationRepository;
import project.notification.usecases.registrationnotificationusecase.SendRegistrationNotificationUseCase;

import static org.junit.jupiter.api.Assertions.*;

public class SendRegistrationNotificationUseCaseTest {
    private SendRegistrationNotificationUseCase useCase;
    private InMemoryEmailService emailService;
    private InMemoryNotificationRepository notificationRepository;

    @BeforeEach
    void setUp() {
        emailService = new InMemoryEmailService();
        notificationRepository = new InMemoryNotificationRepository();
        useCase = new SendRegistrationNotificationUseCase(emailService, notificationRepository);
    }

    @Test
    void testExecuteRegistrationNotification() {
        // Arrange
        UserRegisteredEvent event = new UserRegisteredEvent(
                "user-123",
                "john.doe@example.com",
                "John Doe"
        );

        // Act
        useCase.execute(event);

        // Assert - Check email was sent
        assertEquals(1, emailService.getSentEmails().size());
    }

    @Test
    void testExecuteMultipleEvents() {
        // Arrange
        UserRegisteredEvent event1 = new UserRegisteredEvent("user-1", "user1@example.com", "User One");
        UserRegisteredEvent event2 = new UserRegisteredEvent("user-2", "user2@example.com", "User Two");
        UserRegisteredEvent event3 = new UserRegisteredEvent("user-3", "user3@example.com", "User Three");

        // Act
        useCase.execute(event1);
        useCase.execute(event2);
        useCase.execute(event3);

        // Assert - Check all emails were sent
        assertEquals(3, emailService.getSentEmails().size());
        assertEquals("user1@example.com", emailService.getSentEmails().get(0).getTo());
        assertEquals("user2@example.com", emailService.getSentEmails().get(1).getTo());
        assertEquals("user3@example.com", emailService.getSentEmails().get(2).getTo());

        // Assert - Check all notifications were saved
        assertEquals(3, notificationRepository.findAll().size());
        assertEquals("user-1", notificationRepository.findAll().get(0).getUserId());
        assertEquals("user-2", notificationRepository.findAll().get(1).getUserId());
        assertEquals("user-3", notificationRepository.findAll().get(2).getUserId());
    }

    @Test
    void testExecuteWithDifferentUser() {
        // Arrange
        UserRegisteredEvent event = new UserRegisteredEvent(
                "user-456",
                "alice.smith@example.com",
                "Alice Smith"
        );

        // Act
        useCase.execute(event);

        // Assert

        SentEmail sentEmail = emailService.getSentEmails().get(0);
        assertEquals("alice.smith@example.com", sentEmail.getTo());
        assertTrue(sentEmail.getBody().contains("Alice Smith"));

        Notification notification = notificationRepository.findAll().get(0);
        assertEquals("user-456", notification.getUserId());
    }

}
