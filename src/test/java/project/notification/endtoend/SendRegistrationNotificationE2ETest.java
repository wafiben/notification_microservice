package project.notification.endtoend;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.event_managment.events.UserRegisteredEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import project.notification.NotificationApplication;
import project.notification.entities.Notification;
import project.notification.interfaces.NotificationRepository;
import project.notification.usecases.registrationnotificationusecase.SendRegistrationNotificationUseCase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(
        classes = NotificationApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@Transactional
public class SendRegistrationNotificationE2ETest {

    @Autowired
    private SendRegistrationNotificationUseCase useCase;

    @Autowired
    private NotificationRepository notificationRepository;


    @BeforeEach
    void setUp() {
        notificationRepository.findAll().clear();
    }

    @Test
    void testSaveAndFindAll() {
        // Arrange
        Notification notification = new Notification("user-123", "REGISTRATION_EMAIL_SENT");

        // Act
        Notification saved = notificationRepository.save(notification);
        List<Notification> all = notificationRepository.findAll();

        // Assert
        assertNotNull(saved);
        assertEquals(1, all.size());
        assertEquals("user-123", all.get(0).getUserId());
        assertEquals("REGISTRATION_EMAIL_SENT", all.get(0).getMessage());
    }

    @Test
    void testExecuteRegistrationNotification_SavesToRealDatabase() {
        // Arrange
        UserRegisteredEvent event = new UserRegisteredEvent(
                "user-123",
                "john.doe@example.com",
                "John Doe"
        );
        // Act
        useCase.execute(event);
//
        // Assert
        List<Notification> notifications = notificationRepository.findAll();
        assertEquals(1, notifications.size());
        assertEquals("user-123", notifications.get(0).getUserId());
    }
}
