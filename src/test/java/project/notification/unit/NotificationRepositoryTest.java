package project.notification.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.notification.entities.Notification;
import project.notification.enums.NotificationMessage;
import project.notification.repository.notification.InMemoryNotificationRepository;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

public class NotificationRepositoryTest {

    private InMemoryNotificationRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryNotificationRepository();
    }

    @Test
    void testSaveAndFindAllNotifications() {
        // Arrange
        Notification notification1 = new Notification("user-1", NotificationMessage.REGISTRATION_EMAIL_SENT.name());
        Notification notification2 = new Notification("user-2", NotificationMessage.REGISTRATION_EMAIL_SENT.name());

        // Act
        repository.save(notification1);
        repository.save(notification2);

        List<Notification> allNotifications = repository.findAll();

        // Assert
        assertEquals(2, allNotifications.size());
    }
}
