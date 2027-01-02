package project.notification.infrastructures.repository.notification;

import org.springframework.stereotype.Repository;
import project.notification.entities.Notification;
import project.notification.interfaces.NotificationRepository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class NotificationRepositoryImpl implements NotificationRepository {

    private final JpaNotificationRepository jpaRepository;

    public NotificationRepositoryImpl(JpaNotificationRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    public Notification save(Notification notification) {
        NotificationObj notificationObj = new NotificationObj(
                notification.id(),
                notification.getMessage()
        );

        // Save to database
        NotificationObj savedObj = jpaRepository.save(notificationObj);

        return new Notification(
                savedObj.getId().toString(),
                savedObj.getMessage()
        );
    }

    public List<Notification> findAll() {
        List<NotificationObj> notificationObjs = jpaRepository.findAll();

        return notificationObjs.stream()
                .map(obj -> new Notification(
                        obj.getId().toString(),
                        obj.getMessage()
                ))
                .collect(Collectors.toList());
    }

    public void deleteAll() {
        jpaRepository.deleteAll();
    }
}
