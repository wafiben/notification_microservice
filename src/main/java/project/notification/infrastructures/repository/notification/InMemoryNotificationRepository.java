package project.notification.infrastructures.repository.notification;

import project.notification.entities.Notification;
import project.notification.interfaces.NotificationRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryNotificationRepository implements NotificationRepository {
    private final List<Notification> notifications = new ArrayList<>();

    public Notification save(Notification notification) {
        notifications.add(notification);
        return notification;
    }

    public List<Notification> findAll() {
        return new ArrayList<>(notifications);
    }

    @Override
    public void deleteAll() {
        notifications.clear();
    }
}
