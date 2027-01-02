package project.notification.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import project.notification.entities.Notification;
import project.notification.interfaces.NotificationRepository;
import project.notification.repository.notification.InMemoryNotificationRepository;
import project.notification.usecases.exceptions.NotificationNotFoundException;
import project.notification.usecases.notification.GetNotificationHistoryUseCase;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NotificationUnitTest {

    private GetNotificationHistoryUseCase getNotificationHistoryUseCase;

    private NotificationRepository notificationRepository;

    @BeforeEach
    void setUp() {
        notificationRepository = new InMemoryNotificationRepository();
        this.getNotificationHistoryUseCase = new GetNotificationHistoryUseCase(notificationRepository);
    }

    @Test
    void shouldGetAllNotification() {
        String id = UUID.randomUUID().toString();
        String message = "PRODUCT_CREATED";

        var notification = new Notification(id, message);

        notificationRepository.save(notification);

        var notifications = getNotificationHistoryUseCase.getNotifications();

        assertEquals(1, notifications.size());
    }

    @Test
    void shouldThowErrorWhenNotificationsEmpty() {
        assertThrows(NotificationNotFoundException.class,
                () -> getNotificationHistoryUseCase.getNotifications());

    }
}
