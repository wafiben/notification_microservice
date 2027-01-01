package project.notification.endtoend;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import project.notification.entities.Notification;
import project.notification.interfaces.NotificationRepository;
import project.notification.usecases.registrationnotificationusecase.SendRegistrationNotificationUseCase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Transactional
public class SendRegistrationNotificationE2ETest extends AbstractIntegrationTest {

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
    void testInfra() {
        String url = baseUrl();
        assertEquals("http://localhost:8095", url);
    }
}


