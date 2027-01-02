package project.notification.usecases.notification;

import org.springframework.stereotype.Component;
import project.notification.entities.Notification;
import project.notification.entities.events.ProductCreatedEvent;
import project.notification.enums.NotificationMessage;
import project.notification.interfaces.NotificationRepository;
import project.notification.interfaces.ProductCreatedNotif;

@Component
public class NotificationUseCaseHandelProductCreated implements ProductCreatedNotif {

    private NotificationRepository notificationRepository;

    public NotificationUseCaseHandelProductCreated(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void handle(ProductCreatedEvent event) {
        Notification notification = new Notification(event.eventId(), NotificationMessage.PRODUCT_CREATED.name());

        notificationRepository.save(notification);
    }
}
