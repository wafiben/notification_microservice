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

    }
}
