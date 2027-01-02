package project.notification.usecases.notification;

import org.springframework.stereotype.Component;
import project.notification.entities.Notification;
import project.notification.entities.errors.NotificationNotFound;
import project.notification.interfaces.NotificationRepository;

import java.util.List;


@Component
public class GetNotificationHistoryUseCase {

    private NotificationRepository notificationRepository;

    public GetNotificationHistoryUseCase(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> getNotifications() {
        var notifications = notificationRepository.findAll();

        if (notifications.isEmpty()) {
            throw new NotificationNotFound();
        }

        return notifications;
    }
}