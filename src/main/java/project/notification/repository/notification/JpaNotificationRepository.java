package project.notification.repository.notification;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaNotificationRepository extends JpaRepository<NotificationObj, Long> {
}
