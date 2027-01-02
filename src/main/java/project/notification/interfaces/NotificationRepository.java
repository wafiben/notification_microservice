package project.notification.interfaces;

import project.notification.entities.Notification;

import java.util.List;

public interface NotificationRepository {
    void save(Notification notification);

    List<Notification> findAll();

    void deleteAll();
}
